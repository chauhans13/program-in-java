package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.ConnectionPool;

import lombok.Synchronized;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class ConnectionPoolImpl implements ConnectionPool{

    private static ConnectionPool connectionPool = null;
    private  int maxConnections;
    private  Queue<DatabaseConnection> availableConnections;
    private  Set<DatabaseConnection> usedConnections;

    private ConnectionPoolImpl(){}
    private ConnectionPoolImpl(int maxConnections){
        this.maxConnections = maxConnections;
        this.availableConnections = new LinkedList<>();
        this.usedConnections = new HashSet<>();
        initializePool();

    }
    public static ConnectionPool getInstance(int maxConnections){
        if(connectionPool == null){
            synchronized(ConnectionPoolImpl.class) {
                if (connectionPool == null)
                    connectionPool = new ConnectionPoolImpl(maxConnections);
            }
        }
        return connectionPool;
    }

    public static void resetInstance(){
        connectionPool = null;
    }
    @Override
    public void initializePool() {
        for(int i=1;i<=maxConnections;i++){
            availableConnections.add(new DatabaseConnection(i));
        }
    }

    @Override
    public DatabaseConnection getConnection() {
        if(availableConnections.isEmpty()){
            throw  new IllegalArgumentException("No available connection in this pool");
        }
        DatabaseConnection connection = availableConnections.poll();
        usedConnections.add(connection);
        return connection;
    }

    @Override
    public void releaseConnection(DatabaseConnection connection) {
        if(connection !=null && usedConnections.remove(connection)){
            availableConnections.offer(connection);
        }
    }

    @Override
    public int getAvailableConnectionsCount() {
        return availableConnections.size();
    }

    @Override
    public int getTotalConnectionsCount() {
        return availableConnections.size() + usedConnections.size();
    }
}
