package com.org.phasezero_catalog_service.dto;

public class ProductResponse {

	private Long id;
    private String partNumber;
    private String partName;
    private String category;
    private double price;
    private int stock;

    public ProductResponse() {
    }

    public ProductResponse(Long id, String partNumber, String partName, String category, double price, int stock) {
        this.id = id;
        this.partNumber = partNumber;
        this.partName = partName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
    public Long getId() {
        return id;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public String getPartName() {
        return partName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
