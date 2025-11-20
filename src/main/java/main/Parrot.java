package main;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;


@Component
public class Parrot {

    private String name;

    @PostConstruct
    public void init() {
        this.name = "Koko";
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
