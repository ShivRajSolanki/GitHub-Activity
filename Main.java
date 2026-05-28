import Model.*;
import Service.*;

public class Main{
    public static void main(String [] args){

        if (args.length == 0){
            System.out.println("Please provide a github Username");
            return;
        }

        String userName = args[0];

       
          String response = GitHubService.fetchGitHubActivity(userName);
         
    if (response.startsWith("Error")
            || response.equals("User not found")) {

        System.out.println(response);
        return;
    }

   Event.displayActivity(response);
}


    }
