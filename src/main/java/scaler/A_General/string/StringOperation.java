package scaler.A_General.string;

/*
  String Operations:

  Problem Description
   Apply the following operations
    1. Concatenate the string with itself
    2. Delete the all upercase letter
    3. Replace each vowel with #.
     you have given string A of size N in both lowercase and uppercase. Return the return string applying in
     following operations.
     Example: A= AbcaZeoB
     Output: bc###bc###
 */
public class StringOperation {
    public static void main(String[] args) {
        String A = "AbcaZeoB";
        String out = getOutput(A);
        System.out.println(out);

}
    private static String getOutput(String a) {
        StringBuilder res = new StringBuilder();

        for(int i=0;i<a.length();i++) {
            if (a.charAt(i) >= 'a' && a.charAt(i) <= 'z') {
                if(a.charAt(i) == 'a' || a.charAt(i) == 'e' || a.charAt(i) == 'i' || a.charAt(i) == 'o' || a.charAt(i) == 'u')
                    res.append("#");
                else
                 res.append(a.charAt(i));
           }
        }
       res.append(res);
        return res.toString();
    }
}
