package local.skinjoin;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.network.ServerLoginPacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Independent workaround for SkinsRestorer issue 2162 on Fabric 26.3.
@Mixin(ServerLoginPacketListenerImpl.class)
abstract class ProfileMixin {
    @Shadow private GameProfile authenticatedProfile;

    // Inside SR's wrapper, the argument already contains the resolved textures.
    // The configuration phase reads the field again after the login packet.
    @Inject(method = "finishLoginAndWaitForClient", at = @At("HEAD"), require = 1)
    private void skinjoin$keepTextures(GameProfile resolved, CallbackInfo callback) {
        GameProfile current = authenticatedProfile;
        if (current != null && current != resolved
                && current.id().equals(resolved.id())
                && current.name().equals(resolved.name())
                && !resolved.properties().get("textures").isEmpty()) {
            authenticatedProfile = resolved;
        }
    }
}
