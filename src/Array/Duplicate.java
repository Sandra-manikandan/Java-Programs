package Array;

public class Duplicate {
    void duplicateElement(int[] arr){
        for(int i=0;i< arr.length;i++){
            for(int j=i+1;j< arr.length;j++){
                if(arr[i] == -1)
                    continue;
                if(arr[i]==arr[j])
                {
                        System.out.print("\nDuplicate Element Found:"+arr[i]);
                        arr[j]=-1;
                }
            }
        }
    }

    int removeDuplicateElement(int[] arr){
        for(int i=0;i< arr.length;i++){
            if(arr[i] == -1)
                continue;
            for(int j=i+1;j< arr.length;j++){
                if(arr[i]==arr[j])
                {
                    System.out.print("\nDuplicate Element Found:"+arr[i]);
                    arr[j]=-1;
                }
            }
        }
        int uniqueCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != -1) {
                arr[uniqueCount] = arr[i];
                uniqueCount++;
            }
        }
        return uniqueCount;
    }
}
