package com.miniwindchill.model;

public class BomItem {
    private int id;
    private int parentPartId;
    private int childPartId;
    private int quantity;
    private String findNumber;

    // Constructor
    public BomItem(int parentPartId, int childPartId, int quantity, String findNumber) {
        this.parentPartId = parentPartId;
        this.childPartId = childPartId;
        this.quantity = quantity;
        this.findNumber = findNumber;
    }

    public BomItem() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getParentPartId() { return parentPartId; }
    public void setParentPartId(int parentPartId) { this.parentPartId = parentPartId; }

    public int getChildPartId() { return childPartId; }
    public void setChildPartId(int childPartId) { this.childPartId = childPartId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getFindNumber() { return findNumber; }
    public void setFindNumber(String findNumber) { this.findNumber = findNumber; }

    @Override
    public String toString() {
        return "\nBOM Item | Parent ID: " + parentPartId +
                " | Child ID: " + childPartId +
                " | Qty: " + quantity +
                " | Find#: " + findNumber;
    }
}