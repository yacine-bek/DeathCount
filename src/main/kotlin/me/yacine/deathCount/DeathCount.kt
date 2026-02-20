package me.yacine.deathCount


import org.bukkit.plugin.java.JavaPlugin

class DeathCount : JavaPlugin() {

    override fun onEnable() {
        server.logger.info("DeathCount plugin has been enabled.")
        this.getCommand("deaths")?.setExecutor(DeathsCommand())
    }

    override fun onDisable() {
        server.logger.info("DeathCount plugin has been disabled.")
    }

}