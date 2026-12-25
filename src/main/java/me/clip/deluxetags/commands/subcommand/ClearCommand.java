package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.storage.Selection;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ClearCommand implements SubCommand {
    private final DeluxeTags plugin;

    public ClearCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.CLEAR)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.CLEAR
            }));
            return;
        }

        if (args.length != 2) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_CLEAR_INCORRECT_ARGS.getConfigValue(null));
            return;
        }

        if (plugin.getTagsHandler().getAllTags().isEmpty()) {
            MsgUtils.msg(sender, Lang.CMD_NO_TAGS_LOADED.getConfigValue(null));
            return;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            MsgUtils.msg(sender, Lang.CMD_TARGET_NOT_ONLINE.getConfigValue(new String[]{
                    args[1]
            }));
            return;
        }

        final DeluxeTag tag = plugin.getTagsHandler().getPlayerActiveTag(target);
        if (tag == null || tag.getDisplayTag(target).isEmpty()) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_CLEAR_NO_TAG_SET.getConfigValue(new String[]{
                    target.getName()
            }));
            return;
        }

        plugin.selectTag(target, Selection.NO_TAG, sender, () -> {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_CLEAR_SUCCESS.getConfigValue(new String[]{target.getName()}));
            if (target != sender) {
                MsgUtils.msg(target, Lang.CMD_ADMIN_CLEAR_SUCCESS_TARGET.getConfigValue(new String[]{sender.getName()}));
            }
        });
    }
}
