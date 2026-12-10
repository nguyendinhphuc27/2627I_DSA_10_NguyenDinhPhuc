import java.util.*;

public class Solution5 {

    public static List<Integer> missingNumbersHash(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : brr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (int num : arr) {
            freq.put(num, freq.get(num) - 1);
        }

        List<Integer> missing = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > 0) {
                missing.add(entry.getKey());
            }
        }

        Collections.sort(missing);
        return missing;
    }

    // Hàm hỗ trợ in kết quả trên 1 dòng cách nhau bởi dấu cách
    private static void printList(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i < list.size() - 1 ? " " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Đọc danh sách A
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        // Đọc danh sách B
        int m = sc.nextInt();
        List<Integer> brr = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            brr.add(sc.nextInt());
        }

        printList(missingNumbersHash(arr, brr));

        sc.close();
    }
}