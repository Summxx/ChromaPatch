package obs07.chroma.forge1710.mixin;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import obs07.chroma.forge1710.AfterPack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = {
	"tectech.thing.block.RenderForgeOfGods",
	"tectech.rendering.EOH.EOHTileEntitySR",
	"gregtech.common.render.BlackholeRenderer",
	"gregtech.common.render.WormholeRenderer",
	"gregtech.common.render.NanoForgeRenderer",
	"goodgenerator.client.render.AntimatterRenderer",
	"gtnhintergalactic.render.RenderSpaceElevatorCable"
}, remap = false)
public abstract class MultiblockEffectMixin {

	@Inject(method = "func_147500_a", at = @At("HEAD"), cancellable = true)
	private void chromapatch$afterPack(TileEntity tile, double x, double y, double z, float partialTicks, CallbackInfo ci) {
		if (AfterPack.render((TileEntitySpecialRenderer) (Object) this, tile, x, y, z, partialTicks)) ci.cancel();
	}
}
