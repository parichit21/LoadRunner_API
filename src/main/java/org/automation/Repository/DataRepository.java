package org.automation.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class DataRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private final File jsonFile = new File("scrapedData.json");

    public void saveData(List<String> data) throws IOException {
        Map<String, String> dataMap = new LinkedHashMap<>();
        int i = 1;
        for (String paragraph : data) {
            dataMap.put("paragraph" + i, paragraph);
            i++;
        }
        mapper.writeValue(jsonFile, dataMap);
    }

    public Map<String, String> getData() throws IOException {
        if (!jsonFile.exists()) {
            throw new IOException("Data file not found. Please call /scrape endpoint first.");
        }
        return mapper.readValue(jsonFile, LinkedHashMap.class);
    }




}
