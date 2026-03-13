package com.qa.project.screens;

public class ProductDetailScreen extends BaseScreen{

    public boolean isGoToSellerButtonExist(){
        return helper.isElementPresentWithText("Satıcıya Git");
    }
}
