package org.example.TaskManagementSystem;
import java.util.Date;
import java.util.Set;

public class task {
    //task1
    //add task,view task
    //task id,task name
    private final int task_id;
    private String task_name;
    private String task_description;
    private Date duedate;
    private Priority priority;//enum class
    private Set<String> categories;
    public task(int task_id,String task_name,String task_description,Date date,Priority priority,Set<String> categories)
    {
        this.task_id=task_id;
        this.task_name=task_name;
        this.task_description=task_description;
        duedate=date;
        this.priority=priority;
        this.categories=categories;
    }

    public int getTask_id() {
        return task_id;
    }

    public String getTaskName()
    {
        return task_name;
    }
    public String getTaskDescription()
    {
        return task_description;
    }

    public Date getDuedate() {
        return duedate;
    }

    public Priority getPriority() {
        return priority;
    }

    public Set<String> getCategories() {
        return categories;
    }
}
