package owlfroggy.terracottaclient.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import owlfroggy.terracottaclient.TCClient;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {
    // item lib thingy
    @Shadow
    @Final
    private Slot slot;

    @Inject(method = "extractWidgetRenderState", at = @At("HEAD"), cancellable = true)
    private void init(GuiGraphicsExtractor context, CallbackInfo info) {
        TCClient.ITEM_LIBRARY_MANAGER.applySlotDecoration(context, this.slot, context.mouseX(), context.mouseY(), info);
    }
}
