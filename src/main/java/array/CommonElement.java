package array;

/*
    Find Common element in three sorted array, o(n), no extra space
    Example:
    Input 1: {1,2,5,7,8,11,19,21,22,28};
    Input 2: {2,3,6,7,15,19,21,28,29,30};
    Input 3: {2,7,8,15,19,21,22,23,28,30}
    Output : 2 7 19 21 28
 */
public class CommonElement {

    public static void commonElementinSortArrayN2(int a[], int b[], int c[]){

        int n = a.length;
        int flag = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(a[i] == b[j]){
                    for(int k=0;k<n;k++){
                        if(a[i] == c[k]){
                        flag = 1;
                            System.out.print(a[i]);
                        }
                    }
                }
            }
            if(flag == 0)
                System.out.println("No have common Element");
        }

    }
    public static void commonElementinSortArrayN(int a[], int b[], int c[]){

        int i=0,j=0,k=0;
        while(i<a.length && j<b.length && k<c.length){
            if(a[i] == b[j] && a[i] == c[k]) {
                System.out.print(a[i]);
                i++;
                j++;
                k++;
            }else if(a[i] > b[j] && a[i] == c[k]){
                j++;
            }else if(a[i] < b[j] && b[j] == c[k]){
                i++;
            }else if(a[i] > c[k] && a[i] == b[j]){
                k++;
            }else if(a[i] > b[j] && a[i] > c[k]){
                j++;k++;
            }else if(a[i] < b[j] && b[j] > c[k]){
                i++;k++;
            }else if(a[i] < c[k] && a[i] < c[k]){
                i++;j++;
            }
        }
    }

    // function to print segregated array
    static void print(int arr[], int n)
    {
         for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
    }
    public static void main(String[] args) {
        int[] a={1,2,5,7,8,11,19,21,22,28};
        int[] b={2,3,6,7,15,19,21,28,29,30};
        int[] c={2,7,8,15,19,21,22,23,28,30};
        System.out.println("--------- Common Element Method-1 complexity o(n2) ------\n");
        commonElementinSortArrayN2(a, b, c);
        a= new int[]{1,2,5,7,8,11,19,21,22,28};
        b = new int[]{2,3,6,7,15,19,21,28,29,30};
        c = new int[]{2,7,8,15,19,21,22,23,28,30};
        System.out.println("\n---------- Common Element Method-2 complexity o(n)----------\n");
        commonElementinSortArrayN(a,b,c);
    }
}
