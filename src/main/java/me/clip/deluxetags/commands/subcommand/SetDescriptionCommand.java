package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class SetDescriptionCommand implements SubCommand {
    private final DeluxeTags plugin;

    public SetDescriptionCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        final Player player = sender instanceof Player ? (Player) sender : null;

        if (!sender.hasPermission(Permissions.SET_DESCRIPTION)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.SET_DESCRIPTION
            }));
            return;
        }

        if (args.length < 3) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DESCRIPTION_INCORRECT.getConfigValue(null));
            return;
        }

        String identifier = args[1];
        DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(identifier);
        if (tag == null) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DESCRIPTION_FAIL.getConfigValue(new String[]{
                    identifier
            }));
            return;
        }

        String desc = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        if (desc.endsWith("_")) {
            desc = desc.substring(0, desc.length() - 1) + " ";
        }

        tag.setDescription(desc);
        plugin.getCfg().saveTag(tag.getPriority(), tag.getIdentifier(), tag.getDisplayTag(),
                tag.getDescription(), tag.getPermission());
        MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_DESCRIPTION_SUCCESS.getConfigValue(new String[]{
                identifier, tag.getDisplayTag(player), desc
        }));
    }
}
