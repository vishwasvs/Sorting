public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {13,46,24,52,20,9};

        int[] res = selectsort(arr);

        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]+" ");
        }
    }
    public static int[] selectsort(int[] arr)
    {
        int n = arr.length;
        for(int i=0;i<=n-2;i++)
        {
            int mini = i;
            for(int j=i;j<=n-1;j++)
            {
                if(arr[j]<arr[mini])
                {
                    mini =j;
                }
            }
            int temp = arr[mini];
            arr[mini]=arr[i];
            arr[i]=temp;
        }
        return arr;
    } 
}

// Time Conplexity : o(n)  --best , avg, worst
// space complexity : o(1)