package problems;

public class LargestSum {
    static boolean isValidSum(int[] nums, int k, int highestAllowedSum) {
        int subArrayCount = 1;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > highestAllowedSum) {
                return false;
            }
            if (sum + nums[i] <= highestAllowedSum) {
                sum += nums[i];
            } else {
                subArrayCount++;
                sum = nums[i];
            }
        }
        if (subArrayCount > k) {
            return false;
        } else {
            return true;
        }
    }

    static int arrayLargestSum(int[] nums, int k) {
        int str = nums[0];
        int end = 0;
        int ans = -1;

        for (int i = 0; i < nums.length; i++) {
            end += nums[i];
            str = Integer.max(str, nums[i]);
        }
        while (str <= end) {
            int mid = str + (end - str) / 2;
            if (isValidSum(nums, k, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                str = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 7, 2, 5, 10, 8 };
        int k = 2;
        System.out.println(arrayLargestSum(nums, k));
    }
}
