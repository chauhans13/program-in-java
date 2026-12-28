package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.ConnectionPool;

public class Client {
    public static void main(String[] args) {
        ConnectionPool pool = ConnectionPoolImpl.getInstance(5);
        System.out.println("Total Connections: " + pool.getTotalConnectionsCount());
        System.out.println("Available Connections: " + pool.getAvailableConnectionsCount());

        DatabaseConnection conn1 = pool.getConnection();
        System.out.println("Acquired: " + conn1);
        System.out.println("Available Connections: " + pool.getAvailableConnectionsCount());

        DatabaseConnection conn2 = pool.getConnection();
        System.out.println("Acquired: " + conn2);
        System.out.println("Available Connections: " + pool.getAvailableConnectionsCount());

        pool.releaseConnection(conn1);
        System.out.println("Released: " + conn1);
        System.out.println("Available Connections: " + pool.getAvailableConnectionsCount());
    }
}
