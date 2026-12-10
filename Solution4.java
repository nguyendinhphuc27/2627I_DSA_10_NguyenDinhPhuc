import java.util.Scanner;

public class Solution4 {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insert(root.left, data);
        else root.right = insert(root.right, data);
        return root;
    }

    // Hàm tìm tổ tiên chung gần nhất
    public static Node lca(Node root, int v1, int v2) {
        if (root == null) return null;
        if (v1 < root.data && v2 < root.data) return lca(root.left, v1, v2);
        if (v1 > root.data && v2 > root.data) return lca(root.right, v1, v2);
        return root;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt(); // Nhập số lượng nút (VD: 6)
        Node root = null;
        while (t-- > 0) {
            int data = scan.nextInt(); // Nhập các nút (VD: 4 2 3 1 7 6)
            root = insert(root, data);
        }
        int v1 = scan.nextInt(); // Nhập v1 (VD: 1)
        int v2 = scan.nextInt(); // Nhập v2 (VD: 7)
        scan.close();

        Node ans = lca(root, v1, v2);
        System.out.println(ans.data); // In ra LCA
    }
}