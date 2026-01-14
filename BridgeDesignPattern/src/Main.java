public class Main {
    public static void main(String[] args) {

        DatebaseConnector mySQLDBConnector = new MySQLDatabaseConnector(new MySqlConnection());
        mySQLDBConnector.connect();
        mySQLDBConnector.executeQuery("SELECT * FROM users");

        DatebaseConnector postgreSQLDBConnector = new PostgreSQLDatabaseConnector(new PostgreSQLConnection());
        postgreSQLDBConnector.connect();
        postgreSQLDBConnector.executeQuery("SELECT * FROM users");
    }
}