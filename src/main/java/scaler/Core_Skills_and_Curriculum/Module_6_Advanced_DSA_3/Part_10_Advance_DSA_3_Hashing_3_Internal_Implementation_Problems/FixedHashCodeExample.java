package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_10_Advance_DSA_3_Hashing_3_Internal_Implementation_Problems;

import java.util.HashMap;

class CustomKey {
    private String key;

    public CustomKey(String key) {
        this.key = key;
    }

    @Override
    public int hashCode() {
        return 1; // Fixed hashcode for every key (BAD PRACTICE)
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CustomKey that = (CustomKey) obj;
        return key.equals(that.key);
    }

    @Override
    public String toString() {
        return "CustomKey{" + "key='" + key + '\'' + '}';
    }
}

public class FixedHashCodeExample {
    public static void main(String[] args) {
        HashMap<CustomKey, String> map = new HashMap<>();

        // Add 100 elements with distinct keys but same hashcode
        for (int i = 1; i <= 100; i++) {
            CustomKey key = new CustomKey("Key" + i);
            map.put(key, "Value" + i);
        }

        System.out.println("Total entries in the map: " + map.size());

        // Try to retrieve a specific key
        CustomKey searchKey = new CustomKey("Key50");
        System.out.println("Value for 'Key50': " + map.get(searchKey));

        // Print the internal structure of the map (for understanding collisions)
        map.forEach((k, v) -> System.out.println("Key: " + k + ", Value: " + v));
    }
}
