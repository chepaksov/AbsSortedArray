package ru.chepaksov;

import java.util.Arrays;

public class AbsSortedArray {

    public static int[] sortedAbs(int[] nums) {
        int[] result = new int[nums.length];
        int offset = nums.length -1;
        int p1 = 0;
        int p2 = nums.length - 1;
        while (p1 <= p2) {
            if (Math.abs(nums[p1]) > Math.abs(nums[p2])) {
                result[offset] = Math.abs(nums[p1]);
                p1++;
            } else {
                result[offset] = Math.abs(nums[p2]);
                p2--;
            }
            offset--;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {-3, -2, 0, 1, 3, 5};

        int[] result = sortedAbs(nums);

        System.out.println("Результат: " + Arrays.toString(result));
    }
}
