package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.ConnectionPool;

public class DatabaseConnection {
    private int id;
    public DatabaseConnection(int id){
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
