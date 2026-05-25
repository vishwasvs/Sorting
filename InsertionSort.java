public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {9,12,14,15,6,8,13};

        int[] res = insertionSort(arr);

        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]+" ");
        }
    }

    public static int[] insertionSort(int[] arr)
    {
        int n = arr.length;
        for(int i=0;i<=n-1;i++)
        {
            int j=i;
            while(j>0 && arr[j-1]>arr[j])
            {
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;

                j--;
            }
        }
        return arr;

    }
}


// time complxity : worst and avg :0(n^2)
// best : 0(n)
// space complxity ;0(1)