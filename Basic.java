import java.util.ArrayList;
import java.util.Collections;

class CV {
    String name;
    private int age;

    CV(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // getter
    void getNameAndAge() {
        System.out.println("Name is: " + name);
        System.out.println("Age is: " + age);
    }

    // setter
    void setAge(int age) {
        this.age = age;
    }

}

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

    static int rotatedSortedArray(int[] nums, int tar) {
        int str = 0;
        int end = nums.length - 1;
        while (str <= end) {
            int mid = str + (end - str) / 2;
            if (nums[mid] == tar) {
                return mid;
            }
            if (nums[str] <= nums[mid]) {// left start
                if (nums[str] <= tar && tar <= nums[mid]) {
                    end = mid - 1;
                } else {
                    str = mid + 1;
                }
            } else {// right start
                if (nums[mid] <= tar && tar <= nums[end]) {
                    str = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        // int[] arr = { 4, 5, 6, 7, 0, 1, 2 };
        // int tar = 2;
        // System.out.println(rotatedSortedArray(arr, tar));

        CV cv1 = new CV("Mito", 16);
        CV cv2 = new CV("Sourob", 20);
        cv1.setAge(12);
        cv1.getNameAndAge();
        cv2.getNameAndAge();
    }
}
// 