package com.wanderlust.planetsapp;

public class Planet {
    private String name;
    private String countMoons;
    private int image;

    public Planet(String name, String countMoons, int image) {
        this.name = name;
        this.countMoons = countMoons;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountMoons() {
        return countMoons;
    }

    public void setCountMoons(String countMoons) {
        this.countMoons = countMoons;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
