public class MultiDimensionalarray {
    public static void main(String[] args) 
    {
        int[][] arr  = {
            { 1,2,3},
            {4,5,6},
            {9,0,8}
        };
        System.out.println("printing the elements");
        // for (int i = 0 ; i < arr.length; i++)
        // {
        //     for(int j = 0 ; j < arr[i].length; j++)
        //     {
        //         System.out.println(arr[i][j]); 
        //     }
        // }
        //using for each loop
        for(int[] a : arr)
        {
            for(int b : a)
            {
                System.out.println(b+"");
            }
            System.out.println();
        }
        }
    
}
