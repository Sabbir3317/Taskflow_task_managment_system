package dao;

import database.DBConnection;
import model.Task;

import java.sql.*;
import java.util.ArrayList;

public class TaskDAO {


    // LOGIN
    public boolean login(String username, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM admins WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }



    // ADD TASK
    public boolean addTask(Task task) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO tasks(title,description,category,priority,due_date,status) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getCategory());
            ps.setString(4, task.getPriority());
            ps.setString(5, task.getDueDate());
            ps.setString(6, task.getStatus());

            return ps.executeUpdate() > 0;


        } catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }



    // ACTIVE TASKS
    public ArrayList<Task> getActiveTasks(){

        ArrayList<Task> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();


            String sql =
                    "SELECT * FROM tasks WHERE status!='Completed' ORDER BY task_id DESC";


            PreparedStatement ps = con.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();


            while(rs.next()){


                Task task = new Task(

                        rs.getInt("task_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("priority"),
                        rs.getString("due_date"),
                        rs.getString("status")

                );


                list.add(task);

            }


        }catch(Exception e){

            e.printStackTrace();

        }


        return list;

    }




    // COMPLETED TASKS
    public ArrayList<Task> getCompletedTasks(){

        ArrayList<Task> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();


            String sql =
                    "SELECT * FROM tasks WHERE status='Completed' ORDER BY task_id DESC";


            PreparedStatement ps = con.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();



            while(rs.next()){


                Task task = new Task(

                        rs.getInt("task_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("priority"),
                        rs.getString("due_date"),
                        rs.getString("status")

                );


                list.add(task);

            }


        }catch(Exception e){

            e.printStackTrace();

        }


        return list;

    }





    // MARK COMPLETE
    public boolean completeTask(int id){


        try{


            Connection con = DBConnection.getConnection();


            String sql =
                    "UPDATE tasks SET status='Completed' WHERE task_id=?";


            PreparedStatement ps = con.prepareStatement(sql);


            ps.setInt(1,id);


            return ps.executeUpdate()>0;


        }catch(Exception e){

            e.printStackTrace();

        }


        return false;

    }





    // RESTORE TASK
    public boolean restoreTask(int id){


        try{


            Connection con = DBConnection.getConnection();


            String sql =
                    "UPDATE tasks SET status='Pending' WHERE task_id=?";


            PreparedStatement ps = con.prepareStatement(sql);


            ps.setInt(1,id);


            return ps.executeUpdate()>0;


        }catch(Exception e){

            e.printStackTrace();

        }


        return false;

    }





    // DELETE TASK
    public boolean deleteTask(int id){


        try{


            Connection con = DBConnection.getConnection();


            String sql =
                    "DELETE FROM tasks WHERE task_id=?";


            PreparedStatement ps = con.prepareStatement(sql);


            ps.setInt(1,id);


            return ps.executeUpdate()>0;


        }catch(Exception e){

            e.printStackTrace();

        }


        return false;

    }



    
    public boolean updateTask(Task task){

    try{

        Connection con = DBConnection.getConnection();

        String sql =
        "UPDATE tasks SET title=?, description=?, category=?, priority=?, due_date=?, status=? WHERE task_id=?";


        PreparedStatement ps =
                con.prepareStatement(sql);


        ps.setString(1, task.getTitle());
        ps.setString(2, task.getDescription());
        ps.setString(3, task.getCategory());
        ps.setString(4, task.getPriority());
        ps.setString(5, task.getDueDate());
        ps.setString(6, task.getStatus());
        ps.setInt(7, task.getTaskId());


        return ps.executeUpdate()>0;


    }catch(Exception e){

        e.printStackTrace();

    }

    return false;

}
    
    
    
    public ArrayList<Task> searchTasks(String keyword, String filter){

    ArrayList<Task> list = new ArrayList<>();

    try{

        Connection con = DBConnection.getConnection();

        String sql;


        if(filter.equals("Title")){

            sql =
            "SELECT * FROM tasks WHERE title LIKE ?";

        }
        else if(filter.equals("Category")){

            sql =
            "SELECT * FROM tasks WHERE category LIKE ?";

        }
        else if(filter.equals("Priority")){

            sql =
            "SELECT * FROM tasks WHERE priority LIKE ?";

        }
        else if(filter.equals("Status")){

            sql =
            "SELECT * FROM tasks WHERE status LIKE ?";

        }
        else{

            sql =
            "SELECT * FROM tasks WHERE title LIKE ? OR category LIKE ? OR priority LIKE ? OR status LIKE ?";

        }



        PreparedStatement ps =
                con.prepareStatement(sql);



        if(filter.equals("All")){


            ps.setString(1,"%"+keyword+"%");
            ps.setString(2,"%"+keyword+"%");
            ps.setString(3,"%"+keyword+"%");
            ps.setString(4,"%"+keyword+"%");


        }
        else{


            ps.setString(1,"%"+keyword+"%");


        }



        ResultSet rs =
                ps.executeQuery();



        while(rs.next()){


            Task task =
                    new Task(

                            rs.getInt("task_id"),

                            rs.getString("title"),

                            rs.getString("description"),

                            rs.getString("category"),

                            rs.getString("priority"),

                            rs.getString("due_date"),

                            rs.getString("status")

                    );


            list.add(task);


        }



    }catch(Exception e){

        e.printStackTrace();

    }


    return list;

}
    


    // DASHBOARD COUNTS

    public int getTotalTasks(){

        return getCount(
                "SELECT COUNT(*) FROM tasks"
        );

    }


    public int getActiveCount(){

        return getCount(
                "SELECT COUNT(*) FROM tasks WHERE status!='Completed'"
        );

    }



    public int getCompletedCount(){

        return getCount(
                "SELECT COUNT(*) FROM tasks WHERE status='Completed'"
        );

    }



    public int getHighPriorityCount(){

        return getCount(
                "SELECT COUNT(*) FROM tasks WHERE priority='High'"
        );

    }



    private int getCount(String sql){


        try{


            Connection con = DBConnection.getConnection();


            PreparedStatement ps =
                    con.prepareStatement(sql);


            ResultSet rs =
                    ps.executeQuery();


            if(rs.next()){

                return rs.getInt(1);

            }


        }catch(Exception e){

            e.printStackTrace();

        }


        return 0;

    }


}