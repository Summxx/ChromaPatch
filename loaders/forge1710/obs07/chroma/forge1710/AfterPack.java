package obs07.chroma.forge1710;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import tectech.thing.block.TileEntityForgeOfGods;

// GregTech multiblock effects have their own GL shaders, wrong inside a shader pack: drawn once it is done
public final class AfterPack {

	private static final int MOST = 64;
	private static final int GL_ALL_ATTRIB_BITS = 0xFFFFF, GL_MODELVIEW = 0x1700, GL_PROJECTION = 0x1701,
		GL_MODELVIEW_MATRIX = 0x0BA6, GL_PROJECTION_MATRIX = 0x0BA7, GL_DEPTH_TEST = 0x0B71, GL_LEQUAL = 0x0203,
		GL_TEXTURE_2D = 0x0DE1, GL_FRAMEBUFFER = 0x8D40, GL_COLOR_ATTACHMENT0 = 0x8CE0, GL_DEPTH_ATTACHMENT = 0x8D00,
		GL_FRAMEBUFFER_COMPLETE = 0x8CD5;

	private static final List<Effect> effects = new ArrayList<>();
	private static final FloatBuffer view = BufferUtils.createFloatBuffer(16), projection = BufferUtils.createFloatBuffer(16);
	private static boolean drawing;
	private static boolean failed;
	private static int target;

	private AfterPack() {}

	private static final class Effect {

		final TileEntitySpecialRenderer renderer;
		final TileEntity tile;
		final double x, y, z;
		final float partialTicks;

		Effect(TileEntitySpecialRenderer renderer, TileEntity tile, double x, double y, double z, float partialTicks) {
			this.renderer = renderer;
			this.tile = tile;
			this.x = x;
			this.y = y;
			this.z = z;
			this.partialTicks = partialTicks;
		}
	}

	public static boolean drawing() {
		return drawing;
	}

	// true: the mod must not draw it
	public static boolean render(TileEntitySpecialRenderer renderer, TileEntity tile, double x, double y, double z, float partialTicks) {
		if (failed || drawing) return false;
		RenderScale.World world = RenderScale.world();
		if (world == RenderScale.World.NONE) return false;
		boolean forge = tile instanceof TileEntityForgeOfGods;
		if (forge) {
			if (!Godforge.ready()) return false;
			Godforge.drawRings((TileEntityForgeOfGods) tile, x, y, z);
		}
		if (world == RenderScale.World.SHADOW) return true;
		Effect effect = new Effect(renderer, tile, x, y, z, partialTicks);
		if (RenderScale.packScale() > 0f) {
			// lower render resolution, the depth doesn't match the screen
			draw(effect);
			return true;
		}
		// unfinished frames
		if (effects.size() >= MOST) effects.clear();
		if (effects.isEmpty()) {
			view.clear();
			projection.clear();
			GL11.glGetFloat(GL_MODELVIEW_MATRIX, view);
			GL11.glGetFloat(GL_PROJECTION_MATRIX, projection);
		}
		effects.add(effect);
		return true;
	}

	private static void draw(Effect effect) {
		drawing = true;
		try {
			effect.renderer.func_147500_a(effect.tile, effect.x, effect.y, effect.z, effect.partialTicks);
		} finally {
			drawing = false;
		}
	}

	public static void flush() {
		if (effects.isEmpty()) return;
		Framebuffer screen = Minecraft.func_71410_x().func_147110_a();
		screen.func_147610_a(true);
		bindDepthBehindGlass(screen);
		GL11.glPushAttrib(GL_ALL_ATTRIB_BITS);
		GL11.glMatrixMode(GL_PROJECTION);
		GL11.glPushMatrix();
		projection.rewind();
		GL11.glLoadMatrix(projection);
		GL11.glMatrixMode(GL_MODELVIEW);
		GL11.glPushMatrix();
		view.rewind();
		GL11.glLoadMatrix(view);
		GL11.glEnable(GL_DEPTH_TEST);
		GL11.glDepthFunc(GL_LEQUAL);
		GL11.glDepthMask(true);
		GL11.glColor4f(1f, 1f, 1f, 1f);
		try {
			for (Effect effect : effects) draw(effect);
		} catch (RuntimeException e) {
			// the mods draw them again
			failed = true;
			e.printStackTrace();
		} finally {
			effects.clear();
			GL11.glMatrixMode(GL_PROJECTION);
			GL11.glPopMatrix();
			GL11.glMatrixMode(GL_MODELVIEW);
			GL11.glPopMatrix();
			GL11.glPopAttrib();
			screen.func_147610_a(true);
		}
	}

	// stained glass and water are in the depth of the screen and would hide the effects
	private static void bindDepthBehindGlass(Framebuffer screen) {
		int depth = RenderScale.depthBehindGlass();
		if (depth <= 0) return;
		if (target == 0) target = GL30.glGenFramebuffers();
		GL30.glBindFramebuffer(GL_FRAMEBUFFER, target);
		GL30.glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, screen.field_147617_g, 0);
		GL30.glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, depth, 0);
		if (GL30.glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) screen.func_147610_a(true);
	}
}
