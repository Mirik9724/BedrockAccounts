package net.Mirik9724.BedrockAccounts

import com.velocitypowered.api.proxy.Player
import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.factory
import org.geysermc.geyser.api.GeyserApi
import org.geysermc.geyser.api.connection.GeyserConnection
import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.log

object BedrockPlayerChecker {
    fun isBedrockPlayer(player: Player): Boolean {
        val connection: GeyserConnection? = GeyserApi.api().connectionByUuid(player.uniqueId)
        return connection != null
    }

    fun logPlayerConnection(player: Player) {
        if (isBedrockPlayer(player)) {
            log.info("new BE player - ${player.username}")
            InterNick.sendPlayerToLimbo(factory, player)
        }
    }
}