package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.tags.DeluxeTag;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public class DeleteCommand implements SubCommand {
    private final DeluxeTags plugin;

    public DeleteCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.DELETE)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.DELETE
            }));
            return;
        }

        if (args.length != 2) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_DELETE_TAG_INCORRECT.getConfigValue(null));
            return;
        }

        String identifier = args[1];
        DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(identifier);
        if (tag == null) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_DELETE_TAG_FAIL.getConfigValue(new String[]{
                    identifier
            }));
            return;
        }

        List<UUID> remove = plugin.getTagsHandler().removeActivePlayers(tag);

        if (plugin.getTagsHandler().unloadTag(tag)) {
            plugin.getCfg().removeTag(identifier);
            if (!plugin.isMySqlStorage()) plugin.removeSavedTags(remove);
            if (remove != null) {
                for (UUID uuid : remove) {
                    Player affected = Bukkit.getPlayer(uuid);
                    if (affected != null) plugin.getTagsHandler().updateTagForPlayer(affected);
                }
            }
            MsgUtils.msg(sender, Lang.CMD_ADMIN_DELETE_TAG_SUCCESS.getConfigValue(new String[]{
                    identifier
            }));
        }
    }
}
