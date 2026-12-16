package problems;

public class BookAllocation {
    static boolean isValid(int[] arr, int n, int m, int maxAllowedPage) {
        int stu = 1;
        int pages = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > maxAllowedPage) {
                return false;
            }
            if (pages + arr[i] <= maxAllowedPage) {
                pages += arr[i];
            } else {
                stu++;
                pages = arr[i];
            }

        }

        if (stu > m) {
            return false;
        } else {
            return true;
        }
    }

    static int allocateBooks(int[] arr, int n, int m) {
        if (m > n) {
            return -1;
        }
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int str = 0;
        int end = sum;
        int ans = -1;
        while (str <= end) {
            int mid = str + (end - str) / 2;
            if (isValid(arr, n, m, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                str = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 15,17,20 };
        int n = 3, m = 2;

        System.out.println(allocateBooks(arr, n, m));
    }
}
