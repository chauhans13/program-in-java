package array;
/*
    Resort the array taking absolute value of negative number, o(n).
    example:
    Given:  {-8,-5,-3,-1,3,6,9}
    Output: {-1,-3,3,-5,6,-8,9}
 */
public class ResortAbsoluteValue {

    public static int[]sortAbsoluteValue(int[] a, int n){
        int i=0,j=n-1;
        while(j!=i){
            if(Math.abs(a[i])> Math.abs(a[i+1])){
                swapF(i,j,a);
                j--;
            }else{
                swapI(i,a);
                swapF(i,j,a);
                j--;
            }
        }
        return a;
    }
    private static void swapF(int i, int j, int[] a) {
        if(Math.abs(a[i])< Math.abs(a[j])){
            return;
        }else{
            int temp;
            temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
    }
    private static void swapI(int i, int[] a) {
        int temp;
        temp = a[i];
        a[i] = a[i+1];
        a[i+1] = temp;
    }



    public static void print(int[] a,int n){
        for(int i=0;i<n;i++){
            System.out.print(a[i]);
        }
    }
    public static void main(String[] args) {
        int[] a = {-8,-5,-3,-1,3,6,9};
        int n = a.length;
        sortAbsoluteValue(a,n);
        System.out.println("Sort absolute Values");
        print(a,n);
    }
}
