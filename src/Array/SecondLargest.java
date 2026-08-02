package Array;

public class SecondLargest {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 5, 6, 20, 4};
            int largest = arr[0];
            int secondlargest=arr[0];
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > largest) {
                    secondlargest=largest;
                    largest = arr[i];
                }

            }

            System.out.println(" Second Largest Element  is:" +  secondlargest);
        }
}

