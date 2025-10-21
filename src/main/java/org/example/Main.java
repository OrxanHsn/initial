package org.example;


import org.example.bots.ChatBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
public class Main {
    public static void main(String[] args) {
        try{
            TelegramBotsApi telegrambotsApi = new TelegramBotsApi(DefaultBotSession.class);
            telegrambotsApi.registerBot(new ChatBot());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }
}