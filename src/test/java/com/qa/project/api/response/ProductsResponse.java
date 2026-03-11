package com.qa.project.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.qa.project.api.models.Product;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductsResponse {


    private List<Product> products;
    private int total;
    private int limit;
    private int skip;
    private String isDeleted;



    private String title;

    public int getSkip() {
        return skip;
    }

    public void setSkip(int skip) {
        this.skip = skip;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public String getTitle() {return title;}

    public void setTitle(String title) {this.title = title;}
    public String getIsDeleted() {return isDeleted;}


}
