package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SelectCommand implements SubCommand {
    private final DeluxeTags plugin;

    public SelectCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {

        final Player player = sender instanceof Player ? (Player) sender : null;

        if (player == null) {
            MsgUtils.msg(sender, "&4This command can only be used in game!");
            return;
        }

        if (!player.hasPermission(Permissions.SELECT)) {
            MsgUtils.msg(player, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.SELECT
            }));
            return;
        }

        if (args.length != 2) {
            MsgUtils.msg(player, Lang.CMD_TAG_SEL_INCORRECT.getConfigValue(null));
            return;
        }

        if (plugin.getTagsHandler().getAllTags().isEmpty()) {
            MsgUtils.msg(player, Lang.CMD_NO_TAGS_LOADED.getConfigValue(null));
            return;
        }

        List<String> availIdentifiers = plugin.getTagsHandler().getPlayerAvailableTagIdentifiers(player);
        if (availIdentifiers.isEmpty()) {
            MsgUtils.msg(player, Lang.CMD_NO_TAGS_AVAILABLE.getConfigValue(null));
            return;
        }

        String identifier = args[1];
        for (String availIdentifier : availIdentifiers) {
            if (!availIdentifier.equalsIgnoreCase(identifier)) {
                continue;
            }
            DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(availIdentifier);
            if (tag == null) {
                continue;
            }
            if (plugin.getTagsHandler().getPlayerActiveTag(player) != tag) {
                plugin.selectTag(player, tag.getIdentifier(), sender, () ->
                        MsgUtils.msg(sender, Lang.CMD_TAG_SEL_SUCCESS.getConfigValue(new String[]{
                                tag.getIdentifier(), tag.getDisplayTag(player)})));
            } else {
                MsgUtils.msg(sender, Lang.CMD_TAG_SEL_FAIL_SAMETAG.getConfigValue(new String[]{
                        tag.getIdentifier(), tag.getDisplayTag(player)}));
            }
            return;
        }

        MsgUtils.msg(player, Lang.CMD_TAG_SEL_FAIL_INVALID.getConfigValue(new String[]{
                identifier
        }));
    }
}
