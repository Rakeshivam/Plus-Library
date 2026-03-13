/**
 * Given an integer array nums sorted in non-decreasing order, remove the
 * duplicates in-place such that unique
 * elements appear only once.
 * 
 * Return K after placing the final result in the first k slots of nums.
 * 
 * Input: nums = [0,1,1,1,2,2,3]
 * Output: 4
 */

public class RemoveDuplicates {

    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0)
            return 0;

        int i = 0;

        for (int j = 1; j < nums.length; j++) {

            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }

        }

        return i + 1;
    }

    public static void main(String[] args) {

        int nums[] = { 0, 1, 1, 1, 2, 2, 3 };

        int k = removeDuplicates(nums);

        System.out.println("Unique elements count: " + k);

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}