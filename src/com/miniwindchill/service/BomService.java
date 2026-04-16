package com.miniwindchill.service;

import com.miniwindchill.dao.BomDAO;
import com.miniwindchill.model.BomItem;

public class BomService {

    private BomDAO bomDAO = new BomDAO();

    public void addBomItem(int parentId, int childId, int quantity, String findNumber) {
        BomItem item = new BomItem(parentId, childId, quantity, findNumber);
        if (bomDAO.addBomItem(item)) {
            System.out.println("✓ BOM item added successfully.");
        }
    }

    public void viewBom(int parentId) {
        System.out.println("\n--- BOM for Part ID: " + parentId + " ---");
        var items = bomDAO.getBomByParentId(parentId);
        if (items.isEmpty()) {
            System.out.println("No BOM items found for this part.");
        }
    }

    public void deleteBomItem(int id) {
        if (bomDAO.deleteBomItem(id)) {
            System.out.println("✓ BOM item removed.");
        }
    }
}