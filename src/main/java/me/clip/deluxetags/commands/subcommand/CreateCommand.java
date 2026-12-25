package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Set;

public class CreateCommand implements SubCommand{
    private final DeluxeTags plugin;

    public CreateCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.CREATE)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.CREATE
            }));
            return;
        }

        if (args.length < 3) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_CREATE_TAG_INCORRECT.getConfigValue(null));
            return;
        }

        String identifier = args[1];
        if (plugin.getTagsHandler().getTagByIdentifier(identifier) != null) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_CREATE_TAG_FAIL.getConfigValue(new String[]{
                    identifier
            }));
            return;
        }

        String tagDisplay = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        if (tagDisplay.isEmpty()) {
            return;
        }

        if (tagDisplay.endsWith("_")) {
            tagDisplay = tagDisplay.substring(0, tagDisplay.length() - 1) + " ";
        }

        int priority = plugin.getTagsHandler().getLoadedTagsAmount() + 1;
        Set<Integer> priorities = plugin.getTagsHandler().getLoadedPriorities();
        if (!priorities.isEmpty()) {
            for (int i = 1; i <= priorities.size() + 1; i++) {
                if (priorities.contains(i)) continue;
                priority = i;
                break;
            }
        }

        DeluxeTag tag = new DeluxeTag(priority, identifier, tagDisplay, "");
        plugin.getTagsHandler().loadTag(tag);
        plugin.getCfg().saveTag(priority, identifier, tagDisplay, "&f", "deluxetags.tag." + identifier);
        MsgUtils.msg(sender, Lang.CMD_ADMIN_CREATE_TAG_SUCCESS.getConfigValue(new String[]{
                identifier, tagDisplay
        }));
    }
}
