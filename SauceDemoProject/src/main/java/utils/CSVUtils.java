package utils;

import java.io.*;
import java.util.*;

public class CSVUtils {
    public static List<Map<String, String>> readCSV(String filePath) {
        List<Map<String, String>> data = new ArrayList<>();
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("❌ CSV File not found at: " + file.getAbsolutePath());
                return data;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String[] headers = br.readLine().split(",");
            String line;

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Map<String, String> map = new HashMap<>();
                for (int i = 0; i < headers.length && i < values.length; i++) {
                    map.put(headers[i].trim(), values[i].trim());
                }
                data.add(map);
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}
