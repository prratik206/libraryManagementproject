/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConnectorDao;

import java.sql.*;





/**
 *
 * @author Nitin
 */
public class ConnectionProvider {
    
    
   
     public static Connection getcon()
     {
         
         try
         {
             Class.forName("com.mysql.cj.jdbc.Driver");
             
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/booklibrary", "root", "root");
             
             return con;
             
         }catch(Exception e)
         {
             e.printStackTrace();
         }
         return null;
         
         
         
     }
    
    

        
}

    

