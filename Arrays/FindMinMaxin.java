

class FindMinMax{
    public static void main(String args[])
    {

int [] example = {2,5,-3,0,12,4,8,3,17};
System.out.println("Minimum number in array is "+findMin(example));
System.out.println("Maximum numbee in array is "+findMax(example));

    }

    static int findMin(int[] arr){
        int min = arr[0];

        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }

        return min;
    }

    static int findMax(int[] arr)
    {
        int max=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        return max;
    }
}