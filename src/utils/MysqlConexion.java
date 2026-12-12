
package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class MysqlConexion {
    public static Connection getConexion(){

        Connection cn=null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String user="root";
            String pass="****";
            String url="jdbc:mysql://localhost:3306/sipadi_db?serverTimezone=America/Lima";

            cn= DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cn;
}
    
}
