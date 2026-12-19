package local.skinjoin;

import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.listeners.AdminInfoListenerAdapter;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.subjects.messages.Message;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = AdminInfoListenerAdapter.class, remap = false)
abstract class JoinNoticeMixin {
    // Only the first chat send in the 15.12.6 admin join callback. Leave
    // update checks, console output and all other warnings untouched.
    @Redirect(method = "lambda$handleConnect$0", require = 1, allow = 1,
        at = @At(value = "INVOKE", ordinal = 0,
            target = "Lnet/skinsrestorer/shared/subjects/SRPlayer;sendMessage("
                + "Lnet/skinsrestorer/shared/subjects/messages/Message;"
                + "[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)V"))
    private void skinjoin$filterNotice(SRPlayer player, Message message, TagResolver[] tags) {
        if (message != Message.OUTDATED) {
            player.sendMessage(message, tags);
        }
    }
}
