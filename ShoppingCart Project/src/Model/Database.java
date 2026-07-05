package Model;

import java.sql.*;

public class Database {
    private String user = "root";
    private String pass = "root@1234";
    private String url = "jdbc:mysql://127.0.0.1:3306/supermarket";
    private Statement statement;


    public Database(){
        try{
            Connection connection = DriverManager.getConnection(url, user, pass);
            statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public Statement getStatement() {
        return statement;
    }
}
