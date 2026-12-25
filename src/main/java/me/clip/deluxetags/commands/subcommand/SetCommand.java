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

public class SetCommand implements SubCommand{
    private final DeluxeTags plugin;

    public SetCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.SET)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.SET
            }));
            return;
        }

        if (args.length != 3) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_INCORRECT_ARGS.getConfigValue(null));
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

        List<String> availIdentifiers = plugin.getTagsHandler().getPlayerAvailableTagIdentifiers(target);
        if (availIdentifiers.isEmpty()) {
            MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_NO_TAGS.getConfigValue(new String[]{
                    target.getName()
            }));
            return;
        }

        String identifier = args[2];
        for (String availIdentifier : availIdentifiers) {
            if (!availIdentifier.equalsIgnoreCase(identifier)) {
                continue;
            }
            DeluxeTag tag = plugin.getTagsHandler().getTagByIdentifier(availIdentifier);
            if (tag == null) {
                continue;
            }
            plugin.selectTag(target, tag.getIdentifier(), sender, () -> {
                MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_SUCCESS.getConfigValue(new String[]{
                        target.getName(), tag.getIdentifier(), tag.getDisplayTag(target)
                }));
                if (target != sender) {
                    MsgUtils.msg(target, Lang.CMD_ADMIN_SET_SUCCESS_TARGET.getConfigValue(new String[]{
                            tag.getIdentifier(), tag.getDisplayTag(target), sender.getName()
                    }));
                }
            });
            return;
        }

        MsgUtils.msg(sender, Lang.CMD_ADMIN_SET_FAIL.getConfigValue(new String[]{
                identifier, target.getName()
        }));
    }
}
