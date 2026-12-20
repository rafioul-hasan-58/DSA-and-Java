package problems;

import java.util.Arrays;

public class AggresiveCow {
    static boolean isValid(int nums[], int C, int minimumDistance) {
        int cow = 1;
        int lastPosition = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - lastPosition >= minimumDistance) {
                cow++;
                lastPosition = nums[i];
            }
            if (cow == C) {
                return true;
            }
        }
        return false;
    }

    static int findMininum(int nums[], int C) {
        Arrays.sort(nums);
        int str = 1;
        int end = nums[nums.length - 1] - nums[0];
        int ans = -1;

        while (str <= end) {
            int mid = str + (end - str) / 2;

            if (isValid(nums, C, mid)) {
                ans = mid;
                str = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 8, 4, 9 };
        int C = 3;
        System.out.println(findMininum(nums, C));
    }
}