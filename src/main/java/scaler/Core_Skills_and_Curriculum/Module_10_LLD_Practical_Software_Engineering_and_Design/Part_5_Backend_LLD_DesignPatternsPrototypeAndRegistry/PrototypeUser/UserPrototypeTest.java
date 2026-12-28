package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_5_Backend_LLD_DesignPatternsPrototypeAndRegistry.PrototypeUser;
public class UserPrototypeTest {
    public static void main(String[] args) {

        UserPrototypeRegistry registry = new UserPrototypeRegistryImpl();


        User adminPrototype = new User(1l, "admin", "admin@example.com", "Admin User", 30,UserType.ADMIN);
        User guestPrototype = new User(2l, "reader", "reader@example.com", "Reader User", 25,UserType.READER);
        
        registry.addPrototype(UserType.ADMIN.toString(), adminPrototype);
        registry.addPrototype(UserType.READER.toString(), guestPrototype);

        // Clone the prototypes
        User clonedAdmin = registry.clone(UserType.ADMIN);
        User clonedGuest = registry.clone(UserType.READER);

        // Print the cloned users
        System.out.println(clonedAdmin);
        System.out.println(clonedGuest);

        // Verify that clones are not the same instance but have the same data
        System.out.println("\nVerification:");
        System.out.println("Admin clone is a different instance: " + (clonedAdmin != adminPrototype));
        System.out.println("Guest clone is a different instance: " + (clonedGuest != guestPrototype));
        System.out.println("Admin clone has the same data: " + clonedAdmin.equals(adminPrototype));
        System.out.println("Guest clone has the same data: " + clonedGuest.equals(guestPrototype));
    }
}
