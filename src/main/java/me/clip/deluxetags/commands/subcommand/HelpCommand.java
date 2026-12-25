package me.clip.deluxetags.commands.subcommand;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class HelpCommand implements SubCommand {
    private final DeluxeTags plugin;

    public HelpCommand(DeluxeTags instance) {
        plugin = instance;
    }

    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        final StringBuilder builder = new StringBuilder();

        String color = Lang.CMD_HELP_COLOR.getConfigValue(null);

        builder.append("&8&m+----------------+").append("\n");
        builder.append(Lang.CMD_HELP_TITLE.getConfigValue(null)).append("\n");
        builder.append(" ").append("\n");

        final StringBuilder perPermissionBuilder = new StringBuilder();

        if (sender.hasPermission(Permissions.GUI)) {
            perPermissionBuilder.append(color).append("/tags").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_TAGS.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.LIST)) {
            perPermissionBuilder.append(color).append("/tags list (all/<playername>)").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_LIST.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.SELECT)) {
            perPermissionBuilder.append(color).append("/tags select <tag>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_SELECT.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.SET)) {
            perPermissionBuilder.append(color).append("/tags set <player> <tag>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_SET.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.CLEAR)) {
            perPermissionBuilder.append(color).append("/tags clear <player>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_CLEAR.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.CREATE)) {
            perPermissionBuilder.append(color).append("/tags create <identifier> <tag>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_CREATE.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.DELETE)) {
            perPermissionBuilder.append(color).append("/tags delete <identifier>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_DELETE.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.SET_DESCRIPTION)) {
            perPermissionBuilder.append(color).append("/tags setdesc <identifier> <tag description>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_SET_DESC.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.SET_ORDER)) {
            perPermissionBuilder.append(color).append("/tags setorder <identifier> <order>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_SET_ORDER.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.SET_DISPLAY)) {
            perPermissionBuilder.append(color).append("/tags setdisplay <identifier> <tag display>").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_ADMIN_SET_DISPLAY.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.RELOAD)) {
            perPermissionBuilder.append(color).append("/tags reload").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_RELOAD.getConfigValue(null)).append("\n");
        }
        if (sender.hasPermission(Permissions.VERSION)) {
            perPermissionBuilder.append(color).append("/tags version").append("\n");
            perPermissionBuilder.append(Lang.CMD_HELP_VERSION.getConfigValue(null)).append("\n");
        }


        if (perPermissionBuilder.length() == 0) {
            MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                    Permissions.GUI
            }));
            return;
        }

        builder.append(perPermissionBuilder);
        builder.append("&8&m+----------------+");

        MsgUtils.msg(sender, builder.toString());
    }
}
