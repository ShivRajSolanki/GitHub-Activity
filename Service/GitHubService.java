package Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class GitHubService {
    
    public static String fetchGitHubActivity(String username){

         try {

            String apiUrl= "https://api.github.com/users/" + username + "/events";

            URL url = new URL(apiUrl);

            HttpURLConnection connection = (HttpURLConnection)url.openConnection();

            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();


            if(responseCode == 404){
                return  "User not found";
            }
            if(responseCode != 200){
                return "Error: API failed";

            }

               BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

        StringBuilder response = new StringBuilder();

        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        return response.toString();

    } catch (Exception e) {
        return "Error: " + e.getMessage();
    }
         

    }


}
