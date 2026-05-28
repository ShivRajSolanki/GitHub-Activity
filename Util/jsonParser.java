package Util;

public class jsonParser {
    public static String extractRepoName(String event) {

    String key = "\"name\":\"";

    int start = event.indexOf(key);

    if (start == -1) {
        return "Unknown Repo";
    }

    start += key.length();

    int end = event.indexOf("\"", start);

    return event.substring(start, end);
}
}
