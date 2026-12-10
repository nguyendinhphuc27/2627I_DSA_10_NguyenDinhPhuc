public class w10_tailop_25021944 {

    static class Pair {
        int min;
        int max;

        public Pair(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    public static Pair findMaxMin(int[] arr, int low, int high) {
        if (low == high) {
            return new Pair(arr[low], arr[low]);
        }

        if (high == low + 1) {
            if (arr[low] > arr[high]) {
                return new Pair(arr[high], arr[low]);
            } else {
                return new Pair(arr[low], arr[high]);
            }
        }

        int mid = (low + high) / 2;

        Pair leftResult = findMaxMin(arr, low, mid);
        Pair rightResult = findMaxMin(arr, mid + 1, high);

        int overallMin = Math.min(leftResult.min, rightResult.min);
        int overallMax = Math.max(leftResult.max, rightResult.max);

        return new Pair(overallMin, overallMax);
    }

    public static void main(String[] args) {
        int[] arr = { 3, 5, 1, 8, 9, 2, -3, 12, 6 };

        if (arr == null || arr.length == 0) {
            System.out.println("Mảng rỗng!");
            return;
        }

        Pair result = findMaxMin(arr, 0, arr.length - 1);

        System.out.println("Dãy số ban đầu:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n--------------------------------");
        System.out.println("Giá trị nhỏ nhất (Min): " + result.min);
        System.out.println("Giá trị lớn nhất (Max): " + result.max);
    }
}