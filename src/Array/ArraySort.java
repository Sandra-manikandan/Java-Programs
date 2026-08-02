package Array;

public class ArraySort {

    public static void main(String[] args){

        int[] arr=new int[10];
        arr = new int[]{50,20,40,10,30};

        for(int i=0;i< arr.length;i++){

            for(int j=0;j< arr.length;j++){
                if(arr[j]>arr[i]){
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        for(int i:arr){
            System.out.println(i);
        }
    }
}

