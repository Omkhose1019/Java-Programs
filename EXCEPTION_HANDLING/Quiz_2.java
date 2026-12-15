public class Quiz_2 {
    void PrintArray(int... arr){
        // after compile it is like ( int[] arr )
        try{
            for(int i =0;i<=arr.length;i++){
                System.out.println(arr[i]);
            }
        }catch(ArrayIndexOutOfBoundsException arbs){
            System.out.println("Further index of array is not accessible");
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,};
        Quiz_2 obj = new Quiz_2();
        obj.PrintArray(arr);
    }
}
