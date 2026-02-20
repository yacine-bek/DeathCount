package me.yacine.deathCount

import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class DeathsCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (sender !is Player) {
            sender.sendMessage("This command can only be run by a player.")
            return true
        }
        val target: Player = if (args.isEmpty()) {
            sender
        } else {
            Bukkit.getPlayer(args[0]) ?: run {
                sender.sendMessage("Player not found.")
                return true
            }
        }
        val deaths = target.getStatistic(org.bukkit.Statistic.DEATHS)
        sender.sendMessage(
            "${target.name} has died ${ChatColor.RED}$deaths${ChatColor.RESET} times."
        )
        return true
    }
}