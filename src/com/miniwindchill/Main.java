package com.miniwindchill;

import com.miniwindchill.service.BomService;
import com.miniwindchill.service.PartService;

import java.util.Scanner;

public class Main {

    static PartService partService = new PartService();
    static BomService bomService = new BomService();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Welcome to Mini Windchill PLM System ");
        System.out.println("========================================");

        while (true) {
            printMenu();
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1 -> createPart();
                case 2 -> partService.listAllParts();
                case 3 -> viewPartById();
                case 4 -> updatePart();
                case 5 -> changeStatus();
                case 6 -> deletePart();
                case 7 -> addBomItem();
                case 8 -> viewBom();
                case 9 -> deleteBomItem();
                case 0 -> {
                    System.out.println("Exiting Mini Windchill. Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("--- Part Management ---");
        System.out.println(" 1. Create New Part");
        System.out.println(" 2. View All Parts");
        System.out.println(" 3. View Part by ID");
        System.out.println(" 4. Update Part");
        System.out.println(" 5. Change Part Status (Workflow)");
        System.out.println(" 6. Delete Part");
        System.out.println("--- BOM Management ---");
        System.out.println(" 7. Add BOM Item");
        System.out.println(" 8. View BOM for a Part");
        System.out.println(" 9. Delete BOM Item");
        System.out.println("--- ---");
        System.out.println(" 0. Exit");
        System.out.print("Enter choice: ");
    }

    static void createPart() {
        System.out.print("Part Number (e.g. PART-001): ");
        String partNumber = sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Description: ");
        String desc = sc.nextLine();
        System.out.print("Created By: ");
        String createdBy = sc.nextLine();
        partService.createPart(partNumber, name, desc, createdBy);
    }

    static void viewPartById() {
        System.out.print("Enter Part ID: ");
        int id = Integer.parseInt(sc.nextLine());
        partService.getPartById(id);
    }

    static void updatePart() {
        System.out.print("Enter Part ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("New Name: ");
        String name = sc.nextLine();
        System.out.print("New Description: ");
        String desc = sc.nextLine();
        partService.updatePart(id, name, desc);
    }

    static void changeStatus() {
        System.out.print("Enter Part ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("New Status (DRAFT / IN_REVIEW / APPROVED / RELEASED / OBSOLETE): ");
        String status = sc.nextLine();
        partService.changeStatus(id, status);
    }

    static void deletePart() {
        System.out.print("Enter Part ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        partService.deletePart(id);
    }

    static void addBomItem() {
        System.out.print("Parent Part ID: ");
        int parentId = Integer.parseInt(sc.nextLine());
        System.out.print("Child Part ID: ");
        int childId = Integer.parseInt(sc.nextLine());
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());
        System.out.print("Find Number (e.g. 10): ");
        String findNum = sc.nextLine();
        bomService.addBomItem(parentId, childId, qty, findNum);
    }

    static void viewBom() {
        System.out.print("Enter Parent Part ID: ");
        int id = Integer.parseInt(sc.nextLine());
        bomService.viewBom(id);
    }

    static void deleteBomItem() {
        System.out.print("Enter BOM Item ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        bomService.deleteBomItem(id);
    }
}