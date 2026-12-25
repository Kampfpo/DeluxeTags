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

import java.util.Collection;
import java.util.stream.Collectors;

public class ListCommand implements SubCommand {
    private final DeluxeTags plugin;

    public ListCommand(DeluxeTags instance) {
        plugin = instance;
    }


    @Override
    public void onCommand(@NotNull CommandSender sender, String[] args) {
        final Player player = sender instanceof Player ? (Player) sender : null;

        if (args.length == 1) {
            if (!sender.hasPermission(Permissions.LIST)) {
                MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                        Permissions.LIST
                }));
                return;
            }

            if (plugin.getTagsHandler().getAllTags().isEmpty()) {
                MsgUtils.msg(sender, Lang.CMD_NO_TAGS_LOADED.getConfigValue(null));
                return;
            }

            Collection<DeluxeTag> tags;

            if (player == null) {
                tags = plugin.getTagsHandler().getAllTags();
            } else {
                tags = plugin.getTagsHandler().getAllTags().stream().filter(tag -> tag.hasPermissionToUse(player)).collect(Collectors.toList());
            }

            if (tags.isEmpty()) {
                MsgUtils.msg(sender, Lang.CMD_TAG_LIST_FAIL.getConfigValue(null));
                return;
            }

            StringBuilder stringBuilder = new StringBuilder();
            for (DeluxeTag tag : tags) {
                stringBuilder
                        .append("&f")
                        .append(tag.getIdentifier())
                        .append("&7:&f")
                        .append(tag.getDisplayTag(player))
                        .append("&a, ");
            }

            String tagsDisplay = stringBuilder.substring(0, stringBuilder.length()-2).trim();
            String amount = String.valueOf(tags.size());
            MsgUtils.msg(sender, Lang.CMD_TAG_LIST.getConfigValue(new String[]{
                    amount, tagsDisplay
            }));

        } else if (args[1].equalsIgnoreCase("all")) {
            if (!sender.hasPermission(Permissions.LIST_ALL)) {
                MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                        Permissions.LIST_ALL
                }));
                return;
            }

            if (plugin.getTagsHandler().getAllTags().isEmpty()) {
                MsgUtils.msg(sender, Lang.CMD_NO_TAGS_LOADED.getConfigValue(null));
                return;
            }

            final Collection<DeluxeTag> tags = plugin.getTagsHandler().getAllTags();
            StringBuilder stringBuilder = new StringBuilder();
            for (DeluxeTag tag : tags) {
                stringBuilder
                        .append("&f")
                        .append(tag.getIdentifier())
                        .append("&7:&f")
                        .append(tag.getDisplayTag(player))
                        .append("&a, ");
            }

            String tagsDisplay = stringBuilder.length() <= 2 ? "" : stringBuilder.substring(0, stringBuilder.length()-2).trim();
            String amount = String.valueOf(tags.size());
            MsgUtils.msg(sender, Lang.CMD_TAG_LIST_ALL.getConfigValue(new String[]{
                    amount, tagsDisplay
            }));

            return;

        } else {
            if (!sender.hasPermission(Permissions.LIST_PLAYER)) {
                MsgUtils.msg(sender, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
                        Permissions.LIST_PLAYER
                }));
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

            Collection<DeluxeTag> tags = plugin.getTagsHandler().getAllTags().stream().filter(tag -> tag.hasPermissionToUse(target)).collect(Collectors.toList());
            StringBuilder stringBuilder = new StringBuilder();

            if (tags.isEmpty()) {
                MsgUtils.msg(sender, Lang.CMD_TAG_LIST_FAIL_TARGET.getConfigValue(new String[]{
                        args[1]
                }));
                return;
            }

            for (DeluxeTag tag : tags) {
                stringBuilder
                        .append("&f")
                        .append(tag.getIdentifier())
                        .append("&7:&f")
                        .append(tag.getDisplayTag(target))
                        .append("&a, ");
            }

            String tagsDisplay = stringBuilder.length() <= 2 ? "" : stringBuilder.substring(0, stringBuilder.length()-2).trim();
            String amount = String.valueOf(tags.size());
            MsgUtils.msg(sender, Lang.CMD_TAG_LIST_TARGET.getConfigValue(new String[]{
                    target.getName(), amount, tagsDisplay
            }));
        }
    }
}
