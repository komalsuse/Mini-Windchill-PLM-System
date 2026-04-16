package com.miniwindchill.service;

import com.miniwindchill.dao.PartDAO;
import com.miniwindchill.model.Part;
import com.miniwindchill.model.WorkflowStatus;

import java.util.List;

public class PartService {

    private PartDAO partDAO = new PartDAO();

    public void createPart(String partNumber, String name, String description, String createdBy) {
        Part part = new Part(partNumber, name, description, createdBy);
        if (partDAO.createPart(part)) {
            System.out.println("✓ Part created successfully: " + partNumber);
        }
    }

    public void listAllParts() {
        List<Part> parts = partDAO.getAllParts();
        if (parts.isEmpty()) {
            System.out.println("No parts found.");
        } else {
            parts.forEach(System.out::println);
        }
    }

    public void getPartById(int id) {
        Part part = partDAO.getPartById(id);
        if (part != null) {
            System.out.println(part);
        } else {
            System.out.println("Part not found with ID: " + id);
        }
    }

    public void updatePart(int id, String newName, String newDescription) {
        if (partDAO.updatePart(id, newName, newDescription)) {
            System.out.println("✓ Part updated. Version incremented.");
        }
    }

    // State machine validation
    public void changeStatus(int id, String newStatusStr) {
        Part part = partDAO.getPartById(id);
        if (part == null) {
            System.out.println("Part not found.");
            return;
        }

        WorkflowStatus current = part.getStatus();
        WorkflowStatus newStatus;

        try {
            newStatus = WorkflowStatus.valueOf(newStatusStr.toUpperCase());
        } catch (Exception e) {
            System.out.println("Invalid status. Use: DRAFT, IN_REVIEW, APPROVED, RELEASED, OBSOLETE");
            return;
        }

        // Validate transition
        if (!isValidTransition(current, newStatus)) {
            System.out.println("✗ Invalid transition: " + current + " → " + newStatus);
            System.out.println("  Allowed: DRAFT→IN_REVIEW→APPROVED→RELEASED→OBSOLETE");
            return;
        }

        if (partDAO.updateStatus(id, newStatus)) {
            System.out.println("✓ Status changed: " + current + " → " + newStatus);
        }
    }

    private boolean isValidTransition(WorkflowStatus current, WorkflowStatus next) {
        switch (current) {
            case DRAFT:     return next == WorkflowStatus.IN_REVIEW;
            case IN_REVIEW: return next == WorkflowStatus.APPROVED || next == WorkflowStatus.DRAFT;
            case APPROVED:  return next == WorkflowStatus.RELEASED;
            case RELEASED:  return next == WorkflowStatus.OBSOLETE;
            case OBSOLETE:  return false;
            default:        return false;
        }
    }

    public void deletePart(int id) {
        if (partDAO.deletePart(id)) {
            System.out.println("✓ Part deleted successfully.");
        }
    }
}