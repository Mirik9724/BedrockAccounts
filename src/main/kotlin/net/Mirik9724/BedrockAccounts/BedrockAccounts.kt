package net.Mirik9724.BedrockAccounts;

import com.google.inject.Inject
import com.velocitypowered.api.event.Subscribe
import com.velocitypowered.api.event.connection.PostLoginEvent
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent
import com.velocitypowered.api.plugin.Dependency
import com.velocitypowered.api.plugin.Plugin
import com.velocitypowered.api.proxy.Player
import com.velocitypowered.api.proxy.ProxyServer
import net.Mirik9724.api.Config
import net.elytrium.limboapi.api.LimboFactory
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import java.io.File


@Plugin(
    id = "bedrockaccounts",
    name = "BedrockAccounts",
    version = BuildConstants.VERSION,
    description = "Allows Bedrock players to enter their Java account upon connecting, and the server logs and handles them like regular Java players. Convenient for alts and alternate accounts, Floodgate for pros. Corrects UUIDs for offline servers.",
    url = "https://modrinth.com/plugin/bedrockaccounts",
    authors = ["Mirik9724"],
    dependencies = [
        Dependency(id = "limboapi"),
        Dependency(id = "geyser")
    ]
)//private var limboFactory: LimboFactory
class BedrockAccounts @Inject constructor(private val server: ProxyServer) {
    companion object {
        lateinit var log: Logger
            private set

        lateinit var factory: LimboFactory
            private set

        lateinit var configData: Map<String, Any>

        val resourcePath = "config.yml"
        val targetDir = File("plugins/BedrockAccounts")

        val conf = File(targetDir, resourcePath)

    }

    @Subscribe
    fun onProxyInitialization(event: ProxyInitializeEvent) {
        log = LoggerFactory.getLogger("BedrockAccounts")

        server.commandManager.register("nick", NickCommand())

        try {
            val configFile = Config.cloneConfigFromJar(resourcePath, targetDir)
            configData = Config.loadYamlConfig(configFile) as? Map<String, Any>
                ?: throw IllegalStateException("Cann`t load config")

            log.info("Update config")
        } catch (e: Exception) {
            log.error("Error update config", e)
        }

        factory = server.pluginManager.getPlugin("limboapi")
            .flatMap { it.instance }
            .map { it as LimboFactory }
            .orElseThrow { IllegalStateException("LimboAPI not found!") }

        try {
            InterNick.createLimboServer(factory)
            log.info("Limbo init OK")
        } catch (e: Exception) {
            log.error("Error Limbo init", e)
        }

        log.info("Plugin ON")
    }

    @Subscribe
    fun onPlayerLogin(event: PostLoginEvent) {
        val player: Player = event.player
        BedrockPlayerChecker.logPlayerConnection(player)
    }
}

