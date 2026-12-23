package obs07.chroma.forge1710;

import com.gtnewhorizon.gtnhlib.client.renderer.vao.IVertexArrayObject;
import com.gtnewhorizon.gtnhlib.client.renderer.vertex.DefaultVertexFormat;
import gregtech.GTMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import org.lwjgl.opengl.GL11;
import tectech.thing.block.TileEntityForgeOfGods;
import tectech.util.StructureVBO;

// The rings of the Forge of the Gods go through the shader pack, see AfterPack for the rest
public final class Godforge {

	private static final int RINGS = 3;
	// same as TecTech
	private static final float[][] NUDGE = {{0f, -1f, 0f}, {0f, -1f, 0f}, {0.5f, -1f, 0f}};
	private static final float[] SPEED = {7f / 6f, -5f / 4f, 3f};
	private static final float BLOCK_LIGHT = 160f, SKY_LIGHT = 240f;

	private static final int GL_ALL_ATTRIB_BITS = 0xFFFFF, GL_DEPTH_TEST = 0x0B71, GL_ALPHA_TEST = 0x0BC0, GL_GREATER = 0x0204;

	private static final IVertexArrayObject[] rings = new IVertexArrayObject[RINGS];
	private static int nextRing;

	private Godforge() {}

	// built in order, again on a texture reload
	public static void addRing(StructureVBO ring) {
		int i = nextRing;
		nextRing = (nextRing + 1) % RINGS;
		if (rings[i] != null) rings[i].delete();
		rings[i] = ring.build(DefaultVertexFormat.POSITION_TEXTURE_NORMAL);
	}

	static boolean ready() {
		return rings[RINGS - 1] != null;
	}

	static void drawRings(TileEntityForgeOfGods tile, double x, double y, double z) {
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
}
