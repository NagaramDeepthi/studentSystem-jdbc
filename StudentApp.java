import java.sql.*;
import java.util.Scanner;

public class StudentApp {
    private static final String url="jdbc:mysql://localhost:3306/ myDataBase";
    private static final String username="root";
    private static final String password="mysql";
   public static Scanner sc=new Scanner(System.in);
   
      public static void addStudent(Connection conn) {
        System.out.println("Enter Student name");
        String name = sc.next();
        System.out.println("Enter Student email");
        String email = sc.next();
        System.out.println("Enter Student age");
        int age = sc.nextInt();
        try {
            String query = "Insert into student(name,email,age) values(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student added successfully");
            } else {
                System.out.println("Something went wrong");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void viewStudent(Connection conn){
          try {
              String query = "Select * from student";
              PreparedStatement ps=conn.prepareStatement(query);
              ResultSet rs=ps.executeQuery();
              while(rs.next()){
                  int id=rs.getInt("id");
                  String name=rs.getString("name");
                  String email=rs.getString("email");
                  int age=rs.getInt("age");
                  System.out.println(id+" "+name+" "+email+" "+age);

              }
              

          } catch (SQLException e) {
             System.out.println(e.getMessage());
          }

    }
    public static void updateStudent(Connection conn){
           System.out.println("Enter Student id of table to change paramenters");
               int id=sc.nextInt();
            System.out.println("Enter Student name");
           String name = sc.next();
           System.out.println("Enter Student email");
           String email = sc.next();
          System.out.println("Enter Student age");
         int age = sc.nextInt();
                 try{
                String query="Update Student SET name=?,email=?,age=? where id=?";
               PreparedStatement ps= conn.prepareStatement(query);
             ps.setString(1,name);
             ps.setString(2,email);
             ps.setInt(3,age);
             ps.setInt(4,id);
                        int rows=ps.executeUpdate();
                        if (rows > 0) {
                            System.out.println("Student updated successfully");
                        }
                        else  {
                            System.out.println("Something went wrong");
                        }
          }
          catch(SQLException e){
              System.out.println(e.getMessage());
          }


    }
    public static void deleteStudent(Connection conn) {
        System.out.println("Enter Student name");
        String name = sc.next();

        try {
            String query = "Delete from Student where name=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1,name);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully");
            }
            else {
                System.out.println("Something went wrong");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }


    }


    public static void main(String[] args) {
        Connection conn=null;
            ResultSet rs=null;
            PreparedStatement ps=null;


         try{
             Class.forName("com.mysql.cj.jdbc.Driver");
         }
         catch (ClassNotFoundException e){
             System.out.println(e.getMessage());
         }
         try{
           conn= DriverManager.getConnection(url,username,password);
           while(true){
               System.out.println("1.Add Student");
               System.out.println("2.view Student");
               System.out.println("3.update Student");
               System.out.println("4.Delete Student");
               System.out.println("5.Exit");
               System.out.println("Enter choice :");
               int key=sc.nextInt();
               if(key==5){
                   break;
               }
               switch(key){

                   case 1: {
                       addStudent(conn);
                       break;
                   }
                   case 2:{viewStudent(conn);break;}
                   case 3:{updateStudent(conn);break;}
                   case 4:{deleteStudent(conn);  break;}
                   default:break;

               }

           }

         }
         catch (SQLException e){
            System.out.println(e.getMessage());
         }
         finally {
             try{
                 if(rs!=null)rs.close();
                 if(ps!=null)ps.close();
                 if(conn!=null)conn.close();
             }
             catch(SQLException e){
                 System.out.println(e.getMessage());
             }
         }


    }

}
