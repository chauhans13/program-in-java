package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;

public abstract class User {

    private String userId;
    private String name;
    private String contactInfo;
    private static int totalUser = 0;

    public abstract void displayDashboard();
    public abstract boolean canBorrowBooks();

    public User(){
        this.userId = generateUniqueId();
    }

    public User(String name, String contactInfo) {
        this.userId = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
    }

    public User(User user){
        this.userId = generateUniqueId();
        this.name = user.name;
        this.contactInfo = user.getContactInfo();
    }
    private  String generateUniqueId(){
        ++totalUser;
        return String.valueOf(totalUser);
    }
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public static int getTotalUser() {
        return totalUser;
    }
}
