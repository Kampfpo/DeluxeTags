package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class SetOrderCommand implements SubCommand{
    private final DeluxeTags plugin;

    public SetOrderCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.SET_ORDER)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.SET_ORDER
            }));
            return;
        }

        if (args.length < 3) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_ORDER_INCORRECT.getConfigValue(null));
            return;
        }

        DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(args[1]);
        if (tag == null) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_ORDER_FAIL.getConfigValue(new String[]{
                    args[1]
            }));
            return;
        }

        int priority;
        try {
            priority = Integer.parseInt(args[2]);
        } catch (NumberFormatException ex) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_ORDER_NOT_A_NUMBER.getConfigValue(new String[]{
                    args[2]
            }));
            return;
        }

        if (plugin.getTagsHandler().getLoadedPriorities().contains(priority)) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_ORDER_ALREADY_EXISTS.getConfigValue(new String[]{
                    args[2]
            }));
            return;
        }

        plugin.getTagsHandler().unloadTag(tag);
        tag.setPriority(priority);
        plugin.getCfg().saveTag(tag.getPriority(), tag.getIdentifier(), tag.getDisplayTag(),
                tag.getDescription(), tag.getPermission());
        plugin.getTagsHandler().loadTag(tag);
        MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_ORDER_SUCCESS.getConfigValue(new String[]{
                args[2], args[1]
        }));
    }
}
