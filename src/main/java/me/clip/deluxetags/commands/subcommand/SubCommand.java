package me.clip.deluxetags.commands.subcommand;

import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public interface SubCommand {
    public void onCommand(
            @NotNull CommandSender sender,
            final String[] args
    );
}
