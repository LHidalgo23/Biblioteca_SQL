package data1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLConnector {
    private static SQLConnector instance;
    private Connection dbConn;
    private String URL = "jdbc:mysql://localhost:3306/Base";

    private SQLConnector(String user, String password) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbConn = DriverManager.getConnection(URL, user, password);
            System.out.println("Conectado exitosamente!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return dbConn;
    }

    public static SQLConnector getInstance(String user, String password) throws SQLException {
        if (instance == null) {
            instance = new SQLConnector(user, password);
        }else if(instance.getConnection().isClosed()){
            instance = new SQLConnector(user, password);
        }
        return instance;
    }



}
