package utils;

import java.util.List;
import java.util.Map;

public class CredentialUtils {

    public static String getPasswordForUser(String username) {
        List<Map<String, String>> credentials = CSVUtils.readCSV("resources/testdata/credentials.csv");
        for (Map<String, String> row : credentials) {
            if (row.get("Username").equalsIgnoreCase(username)) {
                return row.get("Password");
            }
        }
        throw new RuntimeException("No password found for username: " + username);
    }
}
