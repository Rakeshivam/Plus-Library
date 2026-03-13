/**
 * Given an Array nums containing n distinct numbers in the range [0, n],
 * return the only number in the range that is missing from the array.
 * 
 * Input: nums = [3,0,1]
 * Output: 2
 */

public class MissingNumber {

    /*
     * Simple Formula Method
     * 
     * public static int missingNumber(int arr[]) {
     * 
     * int n = arr.length;
     * 
     * int sum = n * (n + 1) / 2;
     * int arrSum = 0;
     * 
     * for (int i = 0; i < arr.length; i++) {
     * arrSum = arrSum + arr[i];
     * }
     * 
     * return sum - arrSum;
     * 
     * }
     */

    // XOR Method

    public static int missingNumber(int arr[]) {
        int xor = arr.length;

        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ i;
            xor = xor ^ arr[i];
        }
        return xor;
    }

    public static void main(String[] args) {

        int nums[] = { 3, 0, 1 };

        System.out.println("Missing Number is : " + missingNumber(nums));
    }
}