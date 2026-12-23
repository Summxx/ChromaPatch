package org.lwjgl.opengl;
public class GL30 {
	public static int glGenFramebuffers() { return 0; }
	public static void glBindFramebuffer(int target, int id) {}
	public static void glFramebufferTexture2D(int target, int attachment, int texTarget, int texture, int level) {}
	public static int glCheckFramebufferStatus(int target) { return 0; }
}
