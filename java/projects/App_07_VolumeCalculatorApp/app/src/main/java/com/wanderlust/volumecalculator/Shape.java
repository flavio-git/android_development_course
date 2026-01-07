package com.wanderlust.volumecalculator;

public class Shape {
    private String name;
    private int imgResource;

    public Shape(String name, int imgResource) {
        this.name = name;
        this.imgResource = imgResource;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImgResource() {
        return imgResource;
    }

    public void setImgResource(int imgResource) {
        this.imgResource = imgResource;
    }
}

// Cube
// length

// Prism
// area
// height

// Cylinder
// radius of the base
// height

// Sphere
// radius
