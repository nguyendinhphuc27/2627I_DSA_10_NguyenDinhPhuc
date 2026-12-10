import java.util.*;

public class Solution6 {
    static class Node implements Comparable<Node> {
        int val;
        int id;

        Node(int val, int id) {
            this.val = val;
            this.id = id;
        }

        @Override
        public int compareTo(Node other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.id, other.id);
        }
    }

    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> result = new ArrayList<>();
        TreeSet<Node> tree = new TreeSet<>();
        Node mid = null;

        for (int i = 0; i < a.size(); i++) {
            Node curr = new Node(a.get(i), i);
            tree.add(curr);

            if (i == 0) {
                mid = curr;
            } else if (tree.size() % 2 == 1) {
                // Số phần tử chuyển từ chẵn -> lẻ
                if (curr.compareTo(mid) > 0) {
                    mid = tree.higher(mid);
                }
            } else {
                // Số phần tử chuyển từ lẻ -> chẵn
                if (curr.compareTo(mid) < 0) {
                    mid = tree.lower(mid);
                }
            }

            if (tree.size() % 2 == 1) {
                result.add((double) mid.val);
            } else {
                Node nextMid = tree.higher(mid);
                result.add((mid.val + nextMid.val) / 2.0);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }

        List<Double> medians = runningMedian(a);
        for (double m : medians) {
            System.out.printf("%.1f\n", m);
        }
        sc.close();
    }
}