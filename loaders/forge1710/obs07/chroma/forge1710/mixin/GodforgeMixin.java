package obs07.chroma.forge1710.mixin;

import com.gtnewhorizon.gtnhlib.client.renderer.vao.IVertexArrayObject;
import com.gtnewhorizon.gtnhlib.client.renderer.vertex.VertexFormat;
import obs07.chroma.forge1710.AfterPack;
import obs07.chroma.forge1710.Godforge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tectech.util.StructureVBO;

@Mixin(targets = "tectech.thing.block.RenderForgeOfGods", remap = false)
public abstract class GodforgeMixin {

	@Redirect(method = "initRings", at = @At(value = "INVOKE", target = "Ltectech/util/StructureVBO;build(Lcom/gtnewhorizon/gtnhlib/client/renderer/vertex/VertexFormat;)Lcom/gtnewhorizon/gtnhlib/client/renderer/vao/IVertexArrayObject;"))
	private static IVertexArrayObject chromapatch$ring(StructureVBO ring, VertexFormat format) {
		Godforge.addRing(ring);
		return ring.build(format);
	}

	@Inject(method = "renderRings", at = @At("HEAD"), cancellable = true)
	private void chromapatch$rings(CallbackInfo ci) {
		if (AfterPack.drawing()) ci.cancel();
	}
}
