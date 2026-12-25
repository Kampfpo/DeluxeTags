package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class SetDisplayCommand implements SubCommand {
    private final DeluxeTags plugin;

    public SetDisplayCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.SET_DISPLAY)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.SET_DISPLAY
            }));
            return;
        }

        if (args.length < 3) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DISPLAY_INCORRECT.getConfigValue(null));
            return;
        }

        String identifier = args[1];
        DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(identifier);
        if (tag == null) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DISPLAY_FAIL.getConfigValue(new String[]{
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

        tag.setDisplayTag(tagDisplay);
        plugin.getCfg().saveTag(tag.getPriority(), tag.getIdentifier(), tag.getDisplayTag(),
                tag.getDescription(), tag.getPermission());
        MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DISPLAY_SUCCESS.getConfigValue(new String[]{
                identifier, tag.getDisplayTag()
        }));
    }
}
