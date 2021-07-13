package array;

/*
-------------------------------------------------------------------------
    Given an array elements 0,1. sort the array o(n).
    Example:
    Input : {0,1,0,0,1,0,1}
    Output: {0,0,0,0,1,1,1}
-------------------------------------------------------------------------
 */
public class SortArray {
    /*
      Method1  o(n2)
     */
    public static int[] sortArrayN2(int[] arr){

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[j] == 0){
                    int temp;
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        return arr;
    }
    /*
      Method1  o(n)
     */
    public static int[] sortArrayN(int[] arr){
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == 0){
                int temp;
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
        return arr;
    }
    // function to print segregated array
    static void print(int arr[], int n)
    {
       /// System.out.print("Array after segregation is ");
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
    }
    public static void main(String[] args) {
        int[] arr={0,1,0,0,1,0,1};
        int n = arr.length;
        sortArrayN2(arr);
        System.out.println("--------- Sort Method-1 complexity o(n2) ------\n");
        print(arr,n);
        arr= new int[]{0, 1, 0, 0, 1, 0, 1};
        sortArrayN(arr);
        System.out.println("\n---------- Sort Method-2 complexity o(n)----------\n");
        print(arr,n);
    }


}
