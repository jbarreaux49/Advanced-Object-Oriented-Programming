public class throws {
    public static void main(String[] args) {
        try {
            makeDatabaseConnection();
        } catch (HandledException e) {
            // Display custom message to the user
            System.out.println("Code: "+e.getCode()+” Exception Message : ”+e.getMessage());
            // Log the exception detail
            logger.error("Exception: ", e);
        }
    }

    static void makeDatabaseConnection() throws HandledException { // throws permet de dire que si la methode plante on aura une HandleException
        String dbURL = "jdbc:sqlserver://localhost\sqlexpress";
        String userName = "sa";
        String password = "secret";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(dbURL, userName, password);
        } catch (SQLException e) {
            throw new HandledException(DATABASE_EXCEPTION,"Failed to connect to database", e);
        }
    }
}
}
