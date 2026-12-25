package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class ReloadCommand implements SubCommand{
    private final DeluxeTags plugin;

    public ReloadCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {

        if (!sender.hasPermission(Permissions.RELOAD)) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.RELOAD
            }));
            return;
        }

        plugin.reloadConfig();
        plugin.saveConfig();
        plugin.getCfg().reload();

        plugin.getTagsHandler().unloadData();
        plugin.getCfg().loadCategories();
        int loaded = plugin.getCfg().loadTags();

        plugin.reloadFormattingOptions();

        plugin.getLangFile().reloadConfig();
        plugin.getLangFile().saveConfig();
        plugin.loadMessages();

        plugin.reloadGUIOptions();

        plugin.reloadSelectionStorage(sender);

        MsgUtils.msg(sender, Lang.CMD_ADMIN_RELOAD.getConfigValue(new String[]{
                String.valueOf(loaded)
        }));
    }
}
