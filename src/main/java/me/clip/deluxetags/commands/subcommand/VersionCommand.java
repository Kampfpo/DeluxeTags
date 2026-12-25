package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class VersionCommand implements SubCommand {
    private final DeluxeTags plugin;

    public VersionCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        if (!sender.hasPermission(Permissions.VERSION)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.VERSION
            }));
            return;
        }

        MsgUtils.msg(
                sender,
                "&8&m+----------------+\n"+
                        "&5&lDeluxeTags &f&o" + plugin.getDescription().getVersion() + "\n" +
                        "&7Created by &f&oextended_clip&7, &f&oGlare&7, &f&oBlitzOffline\n" +
                        "&8&m+----------------+");
    }
}
