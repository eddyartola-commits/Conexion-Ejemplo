package main;

import java.sql.DriverManager;

import java.sql.Connection;

import java.sql.SQLException;

public class Conexion {
    // variable que almacena el usuario Mysql
    //Nuestro gestor tiene el usuario de root  
    private static String User = "root";
    
    //Variable que almacena la contraseña del usuario Mysql
    private static String password = "123456789";
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
 
    public Connection getConnection(){
    
        Connection conx = null;
        
        try{
        
            conx = (Connection)DriverManager.getConnection(Url,User,password);
            System.out.println("Conexion lista");        
        }catch(SQLException e){
        
            System.out.println("Error en la conexion");
        }
        return conx;
        
    }
    
    
    
    
}
    
