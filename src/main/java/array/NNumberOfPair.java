package array;
/*
    https://www.youtube.com/watch?v=ZC4UShhMgWU&list=PLmNK9aRt5JxZA2Vdg11fhuDu4bVEfjFPx
    https://www.youtube.com/watch?v=QqSmZUb3wlg&list=PLmNK9aRt5JxZA2Vdg11fhuDu4bVEfjFPx&index=12
    Number of Selective Arrangements coding solutions
    or
    N number total of pair
    Input: n = 2
    Output: 1
    Explanation:For two elements say {0, 1}, there is only one
                possible derangement {1, 0}
    Input: n = 3
    Output: 2
    Explanation:For three elements say {0, 1, 2}, there are two
                possible derangements {2, 0, 1} and {1, 2, 0}
    Input: n = 4
    Output: 9
    Explanation:For four elements say {0, 1, 2, 3}, there are 9
                possible derangements {1, 0, 3, 2} {1, 2, 3, 0}
                {1, 3, 0, 2}, {2, 3, 0, 1}, {2, 0, 3, 1}, {2, 3,
                1, 0}, {3, 0, 1, 2}, {3, 2, 0, 1} and {3, 2, 1, 0}
 */
public class NNumberOfPair {
    /*
    countDer(n) = (n - 1) * [countDer(n - 1) + countDer(n - 2)]
    Time Complexity: T(n) = T(n-1) + T(n-2)
     */
    static int countDer(int n){
        // Base cases
        if (n == 1) return 0;
        if (n == 2) return 1;
        // countDer(n) = (n-1)[countDer(n-1) + der(n-2)]
        return (n - 1) * (countDer(n - 1) + countDer(n - 2));
    }
    /*
     Function to count  derangements
    Time Complexity : O(n)
    Auxiliary Space : O(n)
     */
    static int countDerBetter(int n) {
        // Create an array to store
        // counts for subproblems
        int der[] = new int[n + 1];
        // Base cases
        der[1] = 0;
        der[2] = 1;
       // Fill der[0..n] in bottom up
        // manner using above recursive
        // formula
        for (int i = 3; i <= n; ++i)
            der[i] = (i - 1) * (der[i - 1] + der[i - 2]);
        // Return result for n
        return der[n];
    }
    /*
        Function to count derangements
        Time Complexity: O(n)
        Auxiliary Space: O(1)
     */
    static int countDerMoreBetter(int n) {
        // Base case
        if(n == 1 || n == 2) {
            return n-1;
        }
        // Variable for storing prev values
        int a = 0;
        int b = 1;
        // manner using above recursive formula
        for (int i = 3; i <= n; ++i) {
            int cur = (i-1)*(a+b);
            a = b;
            b = cur;
        }
        // Return result for n
        return b;
    }
    static int countDerBadSol(int n) {
        int count = 0;
        for(int i = 0; i<n;i++) {
            for(int j = 0;j<n;j++) {
                if(gcd(i,j) == 1)
                    count++;
            }
        }
        return count;
    }
    static int gcd(int a, int b){
        if (a == 0)
            return b;
        if (b == 0)
            return a;
        if (a == b)
            return a;
        if (a > b)
            return gcd(a-b, b);
        return gcd(a, b-a);
    }
    // Driver Code
    public static void main (String[] args){
        int n = 4;
        System.out.println( "Count of Derangements is " +countDer(n));
        System.out.println( "Count of Efficient Solution is " +countDerBetter(n));
        System.out.println( "Count of More Efficient Solution is " +countDerMoreBetter(n));
        System.out.println( "Count of More bad Solution is " +countDerBadSol(n));

    }
}
