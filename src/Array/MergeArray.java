package Array;

class Merge{

    void merge(int[] arr,int[] arr1){
        int arrlength=arr.length+ arr1.length;
        int[] mergerArray=new int[arrlength];

        for(int i=0;i<arr.length;i++){
            mergerArray[i]=arr[i];
        }
        for(int i=0;i<arr1.length;i++){
            mergerArray[arr.length+i]=arr1[i];
        }
        for(int i:mergerArray){
            System.out.println(i);
        }
    }
}
public class MergeArray {

    public static void main(String[] args){

        int[] arr={1,2,3};
        int[] arr1={4,5,6};

        Merge m1=new Merge();
        m1.merge(arr,arr1);
    }
}
