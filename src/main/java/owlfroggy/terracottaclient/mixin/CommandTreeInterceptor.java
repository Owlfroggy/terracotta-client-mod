package owlfroggy.terracottaclient.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import owlfroggy.terracottaclient.TCClient;

@Mixin(ClientCommonPacketListenerImpl.class)
public class CommandTreeInterceptor {
    @Inject(
        method = "handleCommands",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
            shift = At.Shift.AFTER
        )
    )
    private void onCommandTreeReceived(ClientboundCommandsPacket packet, CallbackInfo ci) {
        SuggestionBox box = ((ClientCommonPacketListenerAccessor) TCClient.MCI.getConnection()).getCommandSuggestions();
        @SuppressWarnings("unchecked")
        CommandDispatcher<SuggestionContext> dispatcher = ((CommandBoxAccessor<SuggestionContext>) box).getDispatcher();

        boolean hasLagslayerCommand =
            dispatcher.getRoot()
            .getChildren()
            .stream()
            .anyMatch(node -> node.getName().equals("lagslayer"));

        TCClient.setIsOnDiamondFire(hasLagslayerCommand);
    }
}