package org.example.TaskManagementSystem;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class TaskManager {
    private Map<Integer,task> tasks=new HashMap<>();
    int counterid=0;
    Scanner sc=new Scanner(System.in);
    public void addTask()
    {
        System.out.println("Enter the task name:");

        String name=sc.nextLine();

        System.out.println("Enter the task description:");

        String description=sc.nextLine();

        Date duedate=null;
        while(duedate==null)
        {
            duedate=getDate();
        }
        Priority priority=getPriority();
        Set<String> categories=getCategories();
        tasks.put(++counterid,new task(counterid,name,description,duedate,priority,categories));
        System.out.println("Task added successfully...");

    }
    private Priority getPriority()
    {
        System.out.print("Enter the priority:(HIGH/MEDIUM/LOW)");

        String prioritystr=sc.nextLine().toUpperCase();
        try{
            return Priority.valueOf(prioritystr);
        }catch(IllegalArgumentException e) {
            System.out.print("Priority is invalid ..Defaulting to medium");
            return Priority.MEDIUM;
        }

    }
    private Set<String> getCategories()
    {
        System.out.println("Enter the categories(comma-separated):");
        String categoriesInput=sc.nextLine();
        Set<String> categoriesSet=new HashSet<>();
        String[] parts=categoriesInput.split(",");
        for(String part:parts)
        {
            String trimmed=part.trim();
            if(!trimmed.isEmpty())
            {
                categoriesSet.add(trimmed);
            }
        }
        return categoriesSet;
    }


    private Date getDate()
    {
        System.out.println("Enter the due date:(dd-mm-yy)");

        String str_date=sc.nextLine();
        SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");

        try {
            Date date = dateFormat.parse(str_date);
            if(date.before(new Date()))
            {
                System.out.println("Please enter the future date");
                return null;
            }
            return date;
        } catch (ParseException e) {
            System.out.println("Date is invalid..Please enter the valid date");
        }
        return null;
    }

    public void viewTask()
    {
        for(Map.Entry<Integer,task> task:tasks.entrySet())
        {
            System.out.printf("%-2d. %-8s | Description:%-10s | DueDate:%-10s | Priority:%-6s | Categories:%-12s\n",
                    task.getKey(),
                    task.getValue().getTaskName(),
                    task.getValue().getTaskDescription(),
                    dateToString(task.getValue().getDuedate()),
                    task.getValue().getPriority(),
                    setToString(task.getValue().getCategories())

            );
        }
    }
    private String dateToString(Date duedate)
    {
        SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
        return dateFormat.format(duedate);
    }
    private String setToString(Set<String> categories)
    {
        return String.join(", ",categories);

    }
    public void viewTaskbypriority()
    {
        //key      and values
        //high         task 1
        //medium       task 2
        //low          task 3
        Map<Priority, List<task>> taskByPriority=new HashMap<>();
        //iterating enum priority class -high,medium,low
        for(Priority priority:Priority.values())
        {
            taskByPriority.put(priority,new ArrayList<>());
        }
        for(task task:tasks.values())
        {
            taskByPriority.get(task.getPriority()).add(task);
        }
        viewTask("HIGH",taskByPriority.get(Priority.HIGH));
        viewTask("MEDIUM",taskByPriority.get(Priority.MEDIUM));
        viewTask("LOW",taskByPriority.get(Priority.LOW));
    }
    public void viewTask(String priority,List<task> tasks)
    {
        if(!tasks.isEmpty())
        {
            System.out.println("\n----" + priority + "Priority task----\n");
        }
        for(task task:tasks)
        {
            System.out.printf("%-2d. %-8s | Description:%-10s | DueDate:%-10s | Priority:%-6s\n",
                    task.getTask_id(),
                    task.getTaskName(),
                    task.getTaskDescription(),
                    dateToString(task.getDuedate()),
                    task.getPriority()

            );
        }
    }

}
