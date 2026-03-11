package com.qa.project.api.request;


import com.fasterxml.jackson.annotation.JsonIgnore;

public class ProductsRequest {


    private String title;
    @JsonIgnore
    private int id;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }



}
