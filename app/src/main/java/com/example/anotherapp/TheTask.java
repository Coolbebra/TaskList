package com.example.anotherapp;

public class TheTask {
    private String taskName;
    private String taskText;
    private boolean taskPriority;
    public TheTask(String taskName, String taskText, boolean taskPriority) {
        this.taskName = taskName;
        this.taskText = taskText;
        this.taskPriority = taskPriority;
    }
    @Override
    public String toString() {
        String priority =  taskPriority ? "Срочная" : "Несрочная";
        return taskName + "\n" + taskText + "\n" + priority;
    }
}
