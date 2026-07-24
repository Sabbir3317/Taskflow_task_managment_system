package model;

public class Task {

    private int taskId;
    private String title;
    private String description;
    private String category;
    private String priority;
    private String dueDate;
    private String status;

    // Default Constructor
    public Task() {

    }

    // Constructor without ID (For Insert)
    public Task(String title,
                String description,
                String category,
                String priority,
                String dueDate,
                String status) {

        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = status;

    }

    // Constructor with ID (For View/Edit)
    public Task(int taskId,
                String title,
                String description,
                String category,
                String priority,
                String dueDate,
                String status) {

        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = status;

    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}