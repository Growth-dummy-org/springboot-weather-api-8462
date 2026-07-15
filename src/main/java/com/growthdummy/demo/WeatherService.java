package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Weather> items = new ArrayList<>();
    private long seq = 0;

    public List<Weather> findAll() {
        return items;
    }

    public Weather create(String name) {
        Weather item = new Weather(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Weather item) {
        System.out.println("created weather " + item.getId());
    }
}
