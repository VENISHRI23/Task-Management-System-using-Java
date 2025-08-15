package org.example.TaskManagementSystem;
import java.util.*;



public class main {
    //V1-adding task and viewing task
    //V2-adding task description
    //V3-add due date
    //V4-add priority
    public static void main(String[] args) {
        System.out.println("Welcome");
        Scanner sc=new Scanner(System.in);
        TaskManager taskManager=new TaskManager();
        boolean isRunning=true;
        while(isRunning)
        {
            System.out.println("\n1. Add task\n2. View task\n3. View task by priority\n0. Exit");
            System.out.println("enter userchoice");
            int userchoice=sc.nextInt();

            switch(userchoice)
            {
                case 1:
                    taskManager.addTask();
                    break;
                case 2:
                    taskManager.viewTask();
                    break;
                case 3:
                    taskManager.viewTaskbypriority();
                    break;
                case 0:
                    isRunning=false;



            }

        }
        sc.close();

    }


}
