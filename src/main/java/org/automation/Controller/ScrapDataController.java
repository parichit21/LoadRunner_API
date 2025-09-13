package org.automation.Controller;


import org.automation.Repository.DataRepository;
import org.automation.Service.ScrapDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class ScrapDataController {

    @Autowired
    private ScrapDataService scrapDataService;

    @Autowired
    private DataRepository dataRepository;
//http://localhost:8080/scrape
    @GetMapping("/scrape")
    public String scrapeAndSave() throws IOException {
        List<String> scrapedData = scrapDataService.dataScrapRepo();
        dataRepository.saveData(scrapedData);
        return "Data scraped and saved successfully!";
    }
//http://localhost:8080/data
    @GetMapping("/data")
    public Map<String, String> getData() throws IOException {
        return dataRepository.getData();
    }
}
