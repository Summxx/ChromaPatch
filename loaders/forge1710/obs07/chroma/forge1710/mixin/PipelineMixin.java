package obs07.chroma.forge1710.mixin;

import obs07.chroma.forge1710.Godforge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.coderbot.iris.pipeline.DeferredWorldRenderingPipeline", remap = false)
public abstract class PipelineMixin {

	// the pack's image is on the screen
	@Inject(method = "finalizeLevelRendering", at = @At("RETURN"))
	private void chromapatch$afterPack(CallbackInfo ci) {
		Godforge.afterPack();
	}
}
