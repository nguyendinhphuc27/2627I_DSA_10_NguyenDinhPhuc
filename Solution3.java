import java.util.Scanner;

public class Solution3 {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Hàm chèn đệ quy
    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    // Hàm duyệt Pre-order để kiểm tra kết quả
    public static void preOrder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt(); // Nhập số lượng nút (VD: 6)
        Node root = null;
        while (t-- > 0) {
            int data = scan.nextInt(); // Nhập từng giá trị (VD: 4 2 3 1 7 6)
            root = insert(root, data);
        }
        scan.close();

        preOrder(root); // In kết quả
    }
}