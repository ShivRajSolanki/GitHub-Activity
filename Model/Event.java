package Model;
import Util.*;

public class Event {
    public static void displayActivity(String json) {

         String  [] events = json.split("\\},\\{");

         jsonParser js = new jsonParser();

         for (String event : events) {
             if (event.contains("\"type\":\"PushEvent\"")){
                String repo = js.extractRepoName(event);

            System.out.println("- Pushed commits to " + repo);

        } else if (event.contains("\"type\":\"IssuesEvent\"")) {

            String repo = js.extractRepoName(event);

            System.out.println("- Opened an issue in " + repo);

        } else if (event.contains("\"type\":\"WatchEvent\"")) {

            String repo = js.extractRepoName(event);

            System.out.println("- Starred " + repo);
        }
        else if (event.contains("\"type\":\"CreateEvent\"")) { 
             String repo = js.extractRepoName(event);
            System.out.println("- Created something in " + repo);

             }
             else { 
                String repo = js.extractRepoName(event);
                System.out.println("- Other activity in " + repo); }
}
}
}