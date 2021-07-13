package array;

/*

 */
public class RotateArrayWithOffset {
    private void leftRotate(int[] arr, int offset, int n) {
        for (int i = 0; i < offset; i++)
            leftRotatebyOne(arr, n);
    }
    void leftRotatebyOne(int arr[], int n)
    {
        int i, temp;
        temp = arr[0];
        for (i = 0; i < n - 1; i++)
            arr[i] = arr[i + 1];
        arr[n-1] = temp;
    }
    private void printArray(int[] arr, int n) {
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
    }
    public static void main(String[] args) {
        RotateArrayWithOffset rotate = new RotateArrayWithOffset();
        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        int offset=2;
        int n = arr.length;
        rotate.leftRotate(arr, offset, n);
        rotate.printArray(arr, n);

    }


}
