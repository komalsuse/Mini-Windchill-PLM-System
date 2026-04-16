package com.miniwindchill.model;

public class Part {
    private int id;
    private String partNumber;
    private String name;
    private String description;
    private WorkflowStatus status;
    private int version;
    private String createdBy;

    // Constructor
    public Part(String partNumber, String name, String description, String createdBy) {
        this.partNumber = partNumber;
        this.name = name;
        this.description = description;
        this.createdBy = createdBy;
        this.status = WorkflowStatus.DRAFT;
        this.version = 1;
    }

    // Empty constructor for fetching from DB
    public Part() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public WorkflowStatus getStatus() { return status; }
    public void setStatus(WorkflowStatus status) { this.status = status; }

    public int getVersion() { return version; }
    public void setVersion(int version) { this.version = version; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    @Override
    public String toString() {
        return "\n--- Part Details ---" +
                "\nID          : " + id +
                "\nPart Number : " + partNumber +
                "\nName        : " + name +
                "\nDescription : " + description +
                "\nStatus      : " + status +
                "\nVersion     : " + version +
                "\nCreated By  : " + createdBy +
                "\n--------------------";
    }
}