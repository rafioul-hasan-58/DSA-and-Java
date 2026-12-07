import java.util.ArrayList;
import java.util.Collections;

public class Basic {
    static void mostwater(int[] height) {

        int left = 0;
        int right = height.length - 1;
        int answer = 0;
        while (left < right) {
            int w = right - left;
            int h = Integer.min(height[left], height[right]);
            answer = Integer.max(answer, w * h);

            if (height[left] < height[right]) {
                left++;
            } else if (height[left] == height[right]) {
                right--;
            } else {
                right--;
            }
        }
        System.out.println(answer);
    }

    static void productOfArray(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(nums.length, 1));
        for (int i = 1; i < nums.length; i++) {
            ans.set(i, nums[i - 1] * ans.get(i - 1));
        }
        int suffix = 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            suffix *= nums[i + 1];
            ans.set(i, ans.get(i) * suffix);
        }

        System.out.println(ans);

    }

    static int binarySearch(int[] arr, int tar) {

        int str = 0;
        int end = arr.length - 1;

        while (str <= end) {
            int mid = (str + end) / 2;

            if (tar < arr[mid]) {
                end = mid - 1;
            } else if (tar > arr[mid]) {
                str = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;

    }

    public static void main(String[] args) {
        int[] arr = { 1, 4, 7, 9, 23, 45, 55, 86, 1096 };
        int tar = 5;
        System.out.println(binarySearch(arr, tar));
    }
}
