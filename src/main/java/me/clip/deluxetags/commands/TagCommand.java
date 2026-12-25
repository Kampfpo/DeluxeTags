package me.clip.deluxetags.commands;

import me.clip.deluxetags.DeluxeTags;
import me.clip.deluxetags.commands.subcommand.*;
import me.clip.deluxetags.config.Lang;
import me.clip.deluxetags.utils.MsgUtils;
import me.clip.deluxetags.utils.Permissions;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TagCommand implements CommandExecutor {

  private final DeluxeTags plugin;

  private final SubCommand reloadCommand;
  private final SubCommand clearCommand;
  private final SubCommand setCommand;
  private final SubCommand setDisplayCommand;
  private final SubCommand setOrderCommand;
  private final SubCommand setDescriptionCommand;
  private final SubCommand deleteCommand;
  private final SubCommand createCommand;
  private final SubCommand selectCommand;
  private final SubCommand listCommand;
  private final SubCommand versionCommand;
  private final SubCommand helpCommand;

  public TagCommand(DeluxeTags instance) {
    plugin = instance;

    reloadCommand = new ReloadCommand(instance);
    clearCommand = new ClearCommand(instance);
    setCommand = new SetCommand(instance);
    setDisplayCommand = new SetDisplayCommand(instance);
    setOrderCommand = new SetOrderCommand(instance);
    setDescriptionCommand = new SetDescriptionCommand(instance);
    deleteCommand = new DeleteCommand(instance);
    createCommand = new CreateCommand(instance);
    selectCommand = new SelectCommand(instance);
    listCommand = new ListCommand(instance);
    versionCommand = new VersionCommand(instance);
    helpCommand = new HelpCommand(instance);
  }

  @Override
  public boolean onCommand(@NotNull final CommandSender sender,
                           @NotNull final Command command,
                           @NotNull final String label,
                           final String[] args) {

    final Player player = sender instanceof Player ? (Player) sender : null;

    if (args.length == 0) {
      if (player == null) {

        String builder = "&8&m+----------------+\n" +
                "&5&lDeluxeTags &f&o" + plugin.getDescription().getVersion() + "\n" +
                "&7Created by &f&oextended_clip&7, &f&oGlare&7, &f&oBlitzOffline\n" +
                "Use /tags help for a list of commands\n" +
                "&8&m+----------------+";

        MsgUtils.msg(sender, builder);
        return true;
      }

      if (!player.hasPermission(Permissions.GUI)) {
        MsgUtils.msg(player, Lang.CMD_NO_PERMS.getConfigValue(new String[]{
            Permissions.GUI,
        }));
        return true;
      }

      if (plugin.getTagsHandler().getAllTags().isEmpty()) {
        MsgUtils.msg(player, Lang.CMD_NO_TAGS_LOADED.getConfigValue(null));
        return true;
      }

      if (!plugin.getGUIHandler().openMenu(player, 1)) {
        MsgUtils.msg(player, Lang.CMD_NO_TAGS_AVAILABLE.getConfigValue(null));
      }
      return true;

    } else if (args[0].equalsIgnoreCase("help")) {

      helpCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("version")) {

      versionCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("list")) {

      listCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("select")) {

      selectCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("create")) {

      createCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("delete")) {

      deleteCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("setdesc") || args[0].equalsIgnoreCase("setdescription")) {

      setDescriptionCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("setorder")) {

      setOrderCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("setdisplay")) {

      setDisplayCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("set")) {

      setCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("clear")) {

      clearCommand.onCommand(sender, args);
      return true;

    } else if (args[0].equalsIgnoreCase("reload")) {

      reloadCommand.onCommand(sender, args);
      return true;

    } else {
      MsgUtils.msg(sender, Lang.CMD_INCORRECT_USAGE.getConfigValue(null));
    }
    return true;
  }
}
