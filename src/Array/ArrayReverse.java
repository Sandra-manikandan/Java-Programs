package Array;

public class ArrayReverse {

    public static void main(String[] args){

        int[] arr=new int[10];
        arr = new int[]{1, 2, 3, 4, 5};

        int left=0;
        int right=arr.length-1;
        for(int i=1;left<right;i++){

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        for(int i:arr){
            System.out.print(i);
        }
    }
}
