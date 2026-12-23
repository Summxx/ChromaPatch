package obs07.chroma.forge1710;

import com.gtnewhorizon.gtnhlib.client.renderer.vao.IVertexArrayObject;
import com.gtnewhorizon.gtnhlib.client.renderer.vertex.DefaultVertexFormat;
import gregtech.GTMod;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import tectech.thing.block.TileEntityForgeOfGods;
import tectech.util.StructureVBO;

// TecTech draws the Forge of the Gods with its own GL shaders, wrong inside a shader pack.
// Rings go through the pack, the star and its beam are drawn after it.
public final class Godforge {

	private static final int RINGS = 3, MOST = 32;
	// same as TecTech
	private static final float[][] NUDGE = {{0f, -1f, 0f}, {0f, -1f, 0f}, {0.5f, -1f, 0f}};
	private static final float[] SPEED = {7f / 6f, -5f / 4f, 3f};
	private static final float BLOCK_LIGHT = 160f, SKY_LIGHT = 240f;

	private static final int GL_ALL_ATTRIB_BITS = 0xFFFFF, GL_MODELVIEW = 0x1700, GL_PROJECTION = 0x1701,
		GL_MODELVIEW_MATRIX = 0x0BA6, GL_PROJECTION_MATRIX = 0x0BA7, GL_DEPTH_TEST = 0x0B71, GL_LEQUAL = 0x0203,
		GL_ALPHA_TEST = 0x0BC0, GL_GREATER = 0x0204;

	private static final IVertexArrayObject[] rings = new IVertexArrayObject[RINGS];
	private static int nextRing;

	private static final List<Star> stars = new ArrayList<>();
	private static final FloatBuffer view = BufferUtils.createFloatBuffer(16), projection = BufferUtils.createFloatBuffer(16);
	private static boolean ringsDrawn;
	private static boolean failed;

	private Godforge() {}

	private static final class Star {

		final TileEntitySpecialRenderer renderer;
		final TileEntity tile;
		final double x, y, z;
		final float partialTicks;

		Star(TileEntitySpecialRenderer renderer, TileEntity tile, double x, double y, double z, float partialTicks) {
			this.renderer = renderer;
			this.tile = tile;
			this.x = x;
			this.y = y;
			this.z = z;
			this.partialTicks = partialTicks;
		}
	}

	// built in order, again on a texture reload
	public static void addRing(StructureVBO ring) {
		int i = nextRing;
		nextRing = (nextRing + 1) % RINGS;
		if (rings[i] != null) rings[i].delete();
		rings[i] = ring.build(DefaultVertexFormat.POSITION_TEXTURE_NORMAL);
	}

	public static boolean ringsDrawn() {
		return ringsDrawn;
	}

	// true: TecTech must not draw it
	public static boolean render(TileEntitySpecialRenderer renderer, TileEntity tile, double x, double y, double z, float partialTicks) {
		if (failed || ringsDrawn || rings[RINGS - 1] == null || !(tile instanceof TileEntityForgeOfGods)) return false;
		RenderScale.World world = RenderScale.world();
		if (world == RenderScale.World.NONE) return false;
		drawRings((TileEntityForgeOfGods) tile, x, y, z);
		if (world == RenderScale.World.SHADOW) return true;
		Star star = new Star(renderer, tile, x, y, z, partialTicks);
		if (RenderScale.packScale() > 0f) {
			// lower render resolution, the depth doesn't match the screen
			draw(star);
			return true;
		}
		// unfinished frames
		if (stars.size() >= MOST) stars.clear();
		if (stars.isEmpty()) {
			view.clear();
			projection.clear();
			GL11.glGetFloat(GL_MODELVIEW_MATRIX, view);
			GL11.glGetFloat(GL_PROJECTION_MATRIX, projection);
		}
		stars.add(star);
		return true;
	}

	private static void draw(Star star) {
		ringsDrawn = true;
		try {
			star.renderer.func_147500_a(star.tile, star.x, star.y, star.z, star.partialTicks);
		} finally {
			ringsDrawn = false;
		}
	}

	private static void drawRings(TileEntityForgeOfGods tile, double x, double y, double z) {
		float time = GTMod.clientProxy().getAnimationRenderTicks();
		float blockLight = OpenGlHelper.lastBrightnessX, skyLight = OpenGlHelper.lastBrightnessY;
		Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
		GL11.glPushAttrib(GL_ALL_ATTRIB_BITS);
		OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, BLOCK_LIGHT, SKY_LIGHT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL_DEPTH_TEST);
		GL11.glDepthMask(true);
		GL11.glEnable(GL_ALPHA_TEST);
		GL11.glAlphaFunc(GL_GREATER, 0.1f);
		GL11.glColor4f(1f, 1f, 1f, 1f);
		for (int i = 0; i < RINGS && i < tile.getRingCount(); i++) {
			GL11.glPushMatrix();
			GL11.glTranslatef((float) x + 0.5f, (float) y + 0.5f, (float) z + 0.5f);
			GL11.glRotatef(tile.getRotAngle(), tile.getRotAxisX(), tile.getRotAxisY(), tile.getRotAxisZ());
			GL11.glRotatef(time * SPEED[i] % 360f, 1f, 0f, 0f);
			GL11.glTranslatef(NUDGE[i][0], NUDGE[i][1], NUDGE[i][2]);
			rings[i].render();
			GL11.glPopMatrix();
		}
		OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, blockLight, skyLight);
		GL11.glPopAttrib();
	}

	// the world depth is still bound
	public static void afterPack() {
		if (stars.isEmpty()) return;
		Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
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
			for (Star star : stars) draw(star);
		} catch (RuntimeException e) {
			// TecTech draws it again
			failed = true;
			e.printStackTrace();
		} finally {
			stars.clear();
			GL11.glMatrixMode(GL_PROJECTION);
			GL11.glPopMatrix();
			GL11.glMatrixMode(GL_MODELVIEW);
			GL11.glPopMatrix();
			GL11.glPopAttrib();
		}
	}
}
