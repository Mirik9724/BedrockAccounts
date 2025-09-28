package net.Mirik9724.BedrockAccounts

import com.velocitypowered.api.command.SimpleCommand
import com.velocitypowered.api.proxy.Player
import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.conf
import net.Mirik9724.BedrockAccounts.InterNick.isValidMojangNickname
import net.Mirik9724.api.Config
import net.kyori.adventure.text.Component

class NickCommand : SimpleCommand {
    override fun execute(invocation: SimpleCommand.Invocation) {
        val source = invocation.source()
        val args = invocation.arguments()

        if (source !is Player) {
            source.sendMessage(Component.text(Config.getData(conf, "er-cons").toString()))
            return
        }

        if (args.isEmpty()) {
            source.sendMessage(Component.text(Config.getData(conf, "usage").toString()))
            return
        }

        val nickArg = args[0]

        if (isValidMojangNickname(nickArg)) {
            source.sendMessage(Component.text(Config.getData(conf, "pl-nick").toString().replace("@nick",nickArg)))
        } else {
            source.sendMessage(Component.text(Config.getData(conf, "er-nick").toString()))
        }
    }
}

