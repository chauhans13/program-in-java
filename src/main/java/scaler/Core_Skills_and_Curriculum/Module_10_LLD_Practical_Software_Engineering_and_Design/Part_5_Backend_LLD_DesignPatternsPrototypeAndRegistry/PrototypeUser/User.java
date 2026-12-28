package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeUser;

public class User implements ClonableObject<User>{
    private long userId;

    private String username;
    private String email;
    private String displayName;
    private int age;
    private UserType type;

    public User(long userId, String username, String email, String displayName, int age, UserType type) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.displayName = displayName;
        this.age = age;
        this.type = type;
    }

    public long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getAge() {
        return age;
    }

    public UserType getType() {
        return type;
    }
    public User(){}
    public User(User user){
        this.userId = user.userId;
        this.username = user.username;
        this.email = user.email;
        this.displayName = user.displayName;
        this.age = user.age;
        this.type = user.type;
    }
    @Override
    public User cloneObject() {
        return new User(this);
    }
}