package array;

public class SubArray {
    static void maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int num : nums) {
            currSum += num;
            maxSum = Math.max(currSum, maxSum);
            if (currSum < 0) {
                currSum = 0;
            }
        }
        System.out.println(maxSum);
    }

    static void printSubArray(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;
        for (int st = 0; st < n; st++) {
            int currSum = 0;
            for (int end = st; end < n; end++) {
                currSum += end;
                maxSum = Math.max(maxSum, currSum);
            }

        }
        System.out.println(maxSum);
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        printSubArray(arr);
        // maxSubArray(arr);
    }
}
