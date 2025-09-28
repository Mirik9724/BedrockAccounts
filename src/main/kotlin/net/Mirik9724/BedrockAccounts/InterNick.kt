package net.Mirik9724.BedrockAccounts

import com.velocitypowered.api.proxy.Player
import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.conf
import net.Mirik9724.api.Config
import net.elytrium.limboapi.api.Limbo
import net.elytrium.limboapi.api.LimboFactory
import net.elytrium.limboapi.api.chunk.Dimension
import net.elytrium.limboapi.api.chunk.VirtualWorld
import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.log

object InterNick {
    lateinit var NickWorld: Limbo

    fun isValidMojangNickname(nick: String): Boolean {
        val regex = Regex("^[A-Za-z0-9_]{1,16}$")
        return regex.matches(nick)
    }

    fun createLimboServer(factory: LimboFactory) {
        val dimension = if (Config.getData(conf, "limbo.dimension") == "NETHER") Dimension.NETHER else if (Config.getData(conf, "limbo.dimension") == "OVER") Dimension.OVERWORLD else Dimension.THE_END

        val world: VirtualWorld = factory.createVirtualWorld(
            dimension,
            Config.getData(conf, "limbo.spawn.x").toFloat().toDouble(), Config.getData(conf, "limbo.spawn.y").toFloat().toDouble(), Config.getData(conf, "limbo.spawn.z").toFloat().toDouble(),
            Config.getData(conf, "limbo.spawn.yaw").toDouble().toFloat(), Config.getData(conf, "limbo.spawn.pitch").toDouble().toFloat()
        )

        NickWorld = factory.createLimbo(world)
        log.info("Limbo server create!")
    }

    fun sendPlayerToLimbo(factory: LimboFactory, player: Player) {
        if (::NickWorld.isInitialized) {
            factory.passLoginLimbo(player)
            log.info("Player ${player.username} send in limbo!")
        } else {
            log.info("Limbo donnt created yet!")
        }
    }
}
