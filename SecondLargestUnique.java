public class SecondLargestUnique {

    public static int secondLargest(int[] nums) {
        // Use two variables to track largest and second largest
        Integer largest = null, secondLargest = null;

        for (int num : nums) {
            if (largest == null || num > largest) {
                // update second largest first
                if (largest != null && !largest.equals(num)) {
                    secondLargest = largest;
                }
                largest = num;
            } else if (num != largest) {
                // update second largest only if unique
                if (secondLargest == null || num > secondLargest) {
                    secondLargest = num;
                }
            }
        }

        return secondLargest == null ? -1 : secondLargest;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 5, 2, 5, 6, 6, 1};
        int[] arr2 = {7, 7, 7};

        System.out.println(secondLargest(arr1)); // Output: 5
        System.out.println(secondLargest(arr2)); // Output: -1
    }
}   