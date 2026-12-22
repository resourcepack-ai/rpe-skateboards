package ai.resourcepack.addons.skateboards;

import ai.resourcepack.common.text.MessagesFile;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

import java.util.Map;
import java.util.function.UnaryOperator;

/**
 * Everything the skateboard says, out of {@code messages.yml}: the {@code players}
 * section behind the {@code prefix}, and the {@code console} section as it is.
 *
 * <p>The words are in that file and nowhere in the code. A line the server's
 * copy does not have is the English one from the jar.
 */
final class Messages {

    /** Where the words were before they had a file of their own. */
    private static final Map<String, String> MOVED = Map.of("prefix", "prefix", "messages", "players");

    /** Reads the server's messages.yml. Before config.yml, which older versions kept the words in. */
    Messages(Plugin plugin) {
        ai.resourcepack.common.text.Messages.format(
                text -> ChatColor.translateAlternateColorCodes('&', text), UnaryOperator.identity());
        MessagesFile.load(plugin.getDataFolder().toPath(), MOVED, plugin.getLogger()::warning);
    }

    /** The message for {@code key} behind the prefix, or nothing when the server emptied it. */
    String get(String key, Object... values) {
        String text = raw(key, values);
        return text.isEmpty() ? text : prefix() + text;
    }

    /** The message for {@code key} without the prefix, for building one line out of several. */
    String raw(String key, Object... values) {
        return ai.resourcepack.common.text.Messages.get("players." + key, values);
    }

    String prefix() {
        return ai.resourcepack.common.text.Messages.get("prefix");
    }

    /** A line for the console. */
    static String console(String key, Object... values) {
        return ai.resourcepack.common.text.Messages.get("console." + key, values);
    }

    /** Sends a message, unless there is nothing in it. */
    static void tell(CommandSender to, String message) {
        if (!message.isEmpty()) {
            to.sendMessage(message);
        }
    }
}
