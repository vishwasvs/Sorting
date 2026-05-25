public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {13,46,24,52,20,9};

        int[] res = bubbleSort(arr);

        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]+" ");
        }
    }
    public static int[] bubbleSort(int[] arr)
    {
        int n=arr.length;

        for(int i=n-1;i>=0;i--)
        {
            for(int j=0;j<=i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
}

// Time Complexity : worst : 0(n^2)  best : 0(n)
// space complexity : 0(1)

