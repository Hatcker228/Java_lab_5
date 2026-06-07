package ru.university.textbot;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import config.BotConfig;
import processor.TextProcessor;

public class TextProcessorBot implements LongPollingSingleThreadUpdateConsumer {

    private final TelegramClient telegramClient;

    public TextProcessorBot() {
        telegramClient = new OkHttpTelegramClient(BotConfig.BOT_TOKEN);
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userMessageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            String answerText;

            if (userMessageText.equals("/start")) {
                answerText = "Привет! Я бот для сортировки букв.\n" +
                        "Напиши любое слово или фразу — я уберу пробелы и знаки препинания, " +
                        "а все буквы отсортирую по алфавиту!\n\n" +
                        "Пример: \"программист\" → \"агиммноррпст\"";
            } else if (userMessageText.equals("/help")) {
                answerText = "Отправь мне любой текст.\n" +
                        "Я удалю все небуквенные символы и отсортирую буквы по алфавиту.\n\n" +
                        "Пример: \"Привет, мир!\" → \"вееиирмПрт\"";
            } else {
                String sorted = TextProcessor.sortLetters(userMessageText);
                if (sorted.isEmpty()) {
                    answerText = "⚠️ В сообщении нет букв! Отправь текст с буквами.";
                } else {
                    answerText = "🔤 Результат сортировки:\n" + sorted;
                }
            }

            SendMessage reply = SendMessage
                    .builder()
                    .chatId(chatId)
                    .text(answerText)
                    .build();

            try {
                telegramClient.execute(reply);
            } catch (TelegramApiException e) {
                System.err.println("❌ Ошибка: " + e.getMessage());
                SendMessage errReply = SendMessage
                        .builder()
                        .chatId(chatId)
                        .text("⚠️ Произошла ошибка. Попробуйте еще раз.")
                        .build();
                try {
                    telegramClient.execute(errReply);
                } catch (TelegramApiException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}
