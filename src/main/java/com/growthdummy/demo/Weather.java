package com.growthdummy.demo;

public class Weather {
    private Long id;
    private String name;
    private String owner;

    public Weather() {
    }

    public Weather(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
