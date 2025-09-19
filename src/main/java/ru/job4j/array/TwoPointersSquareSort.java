package ru.job4j.array;

public class TwoPointersSquareSort {

    public static void processArray(int[] nums) {
        if (containsNegative(nums)) {
            reverseArray(nums);
            squareArray(nums);
        } else {
            squareArray(nums);
            reverseArray(nums);
        }
    }

    public static boolean containsNegative(int[] nums) {
        boolean result = false;
        for (int num : nums) {
            if (num < 0) {
                result = true;
                break;
            }
        }
        return result;
    }

    public static void reverseArray(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void squareArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] *= nums[i];
        }
    }
}
