package org.example.bots;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;


public class ChatBot extends TelegramLongPollingBot {


    @Override
    public String getBotUsername() {
        return "OrkhanJavaBot";
    }

    @Override
    public String getBotToken() {
        return "Token";
    }

    @Override
    public void onUpdateReceived(Update update) {
      try {
          if (update.hasMessage())
              System.out.println(update.getMessage().getText());
          Long chatId = update.getMessage().getChatId();

//          SendPhoto sendPhoto =  new SendPhoto();
//          String result = "";
//          Document doc  =  Jsoup.connect("sdfadasfd").get();
//          Elements elements = doc.select("li.product");
//          String name = elements.get(0).selectFirst("h2").text();
//          String price = String.valueOf(String.valueOf(String.valueOf(elements.get(0).selectFirst("span"))));
//          String url = elements.get(0).selectFirst("a").attr("href");
//          result+= "Name: " + name+"\nPrice: "+ price+"\nUrl: "+url;
//
//          InputFile inputFile = new InputFile();
//          inputFile.setMedia("https://cdn.pixabay.com/photo/2022/10/23/14/20/nature-wallpaper-7541423_1280.jpg");
//          sendPhoto.setPhoto(inputFile);
//          sendPhoto.setCaption(result);
//          sendPhoto.setChatId(chatId);
//          execute(sendPhoto);

          SendMessage sendMessage = new SendMessage().getText();
          sendMessage.setChatId(chatId);
          String message = aiMessage(update.getMessage().getText())



      }catch (Exception e){

      }


    }

    public  String aiMessage(String question){
        try{
            Client client = Client.builder().apiKey("AIzaSyD63SNcbzKhZ6piMTkAleMX6CvLQOrtUNM").build();
            GenerateContentResponse response =
                    client.models.generateContent(
                            "gemini-2.5-flash",
                            question + "Maksimum 300 simvol olsun. Cavabi Azerbaycan dilinde ver" ,
                            null);

            return response.text();
        }
        catch (Exception e){
            System.out.println(e.getMessage());

            return  "salam";
        }

    }
}
