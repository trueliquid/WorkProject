package com.example.demo.dataLoaders;

import com.example.demo.domain.entities.GrottoBossEntity;
import com.example.demo.repositories.GrottoBossRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.stream.Stream;

@AllArgsConstructor
@Component
public class GrottoBossLoader implements CommandLineRunner {

    private final GrottoBossRepository repository;

    @Override
    public void run(String... args) {
        if (repository.existsById((short) 283)) {
            return;
        }

        try {
            String url = "https://docs.google.com/spreadsheets/d/1lxX6buuYrnC5mzW7Wv_2Xs5FLrGlzWQQwe-g6G8X2Rk/gviz/tq?tqx=out:csv&sheet=";
            String allMonsterUrl = url + "MonsterValues";
            String normalMonsterUrl = url + "NormalMonsters";

            InputStream is = new URI(allMonsterUrl).toURL().openStream();
            Stream<String> lines = new BufferedReader(new InputStreamReader(is)).lines();
            List<String[]> monsters = lines
                    .skip(282)
                    .limit(12)
                    .map(line -> line.split(","))
                    .toList();

            is = new URI(normalMonsterUrl).toURL().openStream();
            lines = new BufferedReader(new InputStreamReader(is)).lines();
            List<GrottoBossEntity> bosses = lines
                    .skip(282)
                    .map(line -> {
                        String[] entries = line.split(",");
                        short id = Short.parseShort(stripQuotes(entries[0]));
                        String[] monsterValues = monsters.get(id - 283);
                        String name = monsterValues[10];
                        int lp = Integer.parseInt(stripQuotes(entries[0]));
                        int mp = Integer.parseInt(stripQuotes(monsterValues[2]));
                        int ep = Integer.parseInt(stripQuotes(entries[2]));
                        int gold = Integer.parseInt(stripQuotes(entries[3]));
                        int attack = Integer.parseInt(stripQuotes(entries[4]));
                        int defense = Integer.parseInt(stripQuotes(entries[5]));
                        int speed = Integer.parseInt(stripQuotes(entries[6]));
                        String group = monsterValues[1];
                        return new GrottoBossEntity(id, name, lp, mp, ep, gold, attack, defense, speed, group);
                    })
                    .toList();
            repository.saveAll(bosses);
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private String stripQuotes(String toStrip) {
        return toStrip.replace("\"", "");
    }
}
