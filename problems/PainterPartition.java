package problems;

public class PainterPartition {
    static boolean isValid(int[] arr, int m, int maxAllowedUnit) {
        int painter = 1;
        int wb = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxAllowedUnit) {
                return false;
            }
            if (wb + arr[i] <= maxAllowedUnit) {
                wb += arr[i];
            } else {
                painter++;
                wb = arr[i];
            }
        }
        if(painter>m){
            return false;
        }else{
            return true;
        }
    }

    static int partitionpainter(int[] arr, int m) {
        int str = arr[0];
        int end = 0;
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            end += arr[i];
            str = Integer.max(str, arr[i]);
        }
        while (str <= end) {
            int mid = str + (end - str) / 2;
            if (isValid(arr, m, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                str = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 40, 30, 10, 20 };
        int m = 2;
        System.out.println(partitionpainter(arr, m));
    }
}
