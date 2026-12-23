package org.lwjgl.opengl;
public class GL11 {
	public static final int GL_BLEND = 3042, GL_SRC_ALPHA = 770, GL_ONE_MINUS_SRC_ALPHA = 771, GL_VIEWPORT = 2978;
	public static void glEnable(int c) {}
	public static void glDisable(int c) {}
	public static void glBlendFunc(int s, int d) {}
	public static void glColor4f(float r, float g, float b, float a) {}
	public static void glGetInteger(int pname, java.nio.IntBuffer params) {}
	public static void glPushAttrib(int mask) {}
	public static void glPopAttrib() {}
	public static void glPushMatrix() {}
	public static void glPopMatrix() {}
	public static void glMatrixMode(int mode) {}
	public static void glLoadMatrix(java.nio.FloatBuffer m) {}
	public static void glGetFloat(int pname, java.nio.FloatBuffer params) {}
	public static void glTranslatef(float x, float y, float z) {}
	public static void glRotatef(float a, float x, float y, float z) {}
	public static void glDepthMask(boolean on) {}
	public static void glDepthFunc(int f) {}
	public static void glAlphaFunc(int f, float ref) {}
	public static void glViewport(int x, int y, int width, int height) {}
}
