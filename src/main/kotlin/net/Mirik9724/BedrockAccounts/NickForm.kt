//package net.Mirik9724.BedrockAccounts
//
//import com.velocitypowered.api.proxy.Player
//import net.Mirik9724.BedrockAccounts.BedrockAccounts.Companion.conf
//import net.Mirik9724.api.Config
//import org.geysermc.cumulus.CustomForm
//import org.geysermc.geyser.api.GeyserApi
//import net.kyori.adventure.text.Component
//import java.util.UUID
//import java.util.function.BiConsumer
//
//object NickForm {
//
//
//
//    fun showCustomForm(player: Player) {
//        val uuid: UUID = player.uniqueId
//
//        // Создаем кастомную форму
//        val form = CustomForm.builder()
//            .title(Config.getData(conf, "form.title")?.toString() ?: "Установить никнейм")
//            .input(
//                Config.getData(conf, "form.info")?.toString() ?: "Введите ваш никнейм",
//                Config.getData(conf, "form.input")?.toString() ?: "Никнейм"
//            )
//            .responseHandler(BiConsumer { form, responseData ->
//                val response = form.parseResponse(responseData)
//                if (response.isCorrect) {
//                    val inputText = response.next<String>() ?: ""
//                    if (isValidMojangNickname(inputText)) {
//                        player.sendMessage(Component.text("Никнейм успешно установлен: $inputText"))
//                        // Логика для сохранения никнейма
//                    } else {
//                        player.sendMessage(Component.text(Config.getData(conf, "er-nick")?.toString() ?: "Некорректный никнейм."))
//                        showCustomForm(player) // Повторно показываем форму
//                    }
//                } else {
//                    player.sendMessage(Component.text(Config.getData(conf, "form.closed")?.toString() ?: "Форма закрыта."))
//                }
//            })
//            .build()
//
////            .validResultHandler { _, response: CustomFormResponse ->
////                val inputText = response.next<String>() ?: ""
////                if (isValidMojangNickname(inputText)) {
////
////                } else {
////                    player.sendMessage(Component.text(Config.getData(conf, "er-nick").toString()))
////                    showCustomForm(player)
////                }
////            }
////            .closedOrInvalidResultHandler { _, _ ->
////                player.sendMessage(Component.text(Config.getData(conf, "form.closed")?.toString() ?: "Форма закрыта."))
////            }
//
//
//
//        GeyserApi.api().sendForm(uuid, form)
//    }
//}