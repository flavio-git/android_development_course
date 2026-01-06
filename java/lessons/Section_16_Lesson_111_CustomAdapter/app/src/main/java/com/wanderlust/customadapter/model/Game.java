package com.wanderlust.customadapter.model;

public class Game {
    private String title;
    private String publisher;
    private int imgResource;

    public Game(String title, String publisher, int imgResource) {
        this.title = title;
        this.publisher = publisher;
        this.imgResource = imgResource;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getImgResource() {
        return imgResource;
    }

    public void setImgResource(int imgResource) {
        this.imgResource = imgResource;
    }
}
