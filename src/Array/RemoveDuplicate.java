package Array;

import Array. Duplicate;

import java.util.Scanner;

public class RemoveDuplicate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Size of an array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the No of Elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Duplicate dup1=new Duplicate();
        int uniqueLength=dup1.removeDuplicateElement(arr);

        System.out.println("Array after removing duplicates: ");
        for (int i = 0; i < uniqueLength; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}


