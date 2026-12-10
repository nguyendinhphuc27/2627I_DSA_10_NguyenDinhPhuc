public class Solution5  {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    public static boolean checkBST(Node root) {
        return checkBSTHelper(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static boolean checkBSTHelper(Node node, int min, int max) {
        if (node == null) return true;
        if (node.data <= min || node.data >= max) return false;
        return checkBSTHelper(node.left, min, node.data)
                && checkBSTHelper(node.right, node.data, max);
    }

    public static void main(String[] args) {
        Node validRoot = new Node(4);
        validRoot.left = new Node(2);
        validRoot.right = new Node(6);
        validRoot.left.left = new Node(1);
        validRoot.left.right = new Node(3);
        System.out.println("Test 1 (Hợp lệ): " + (checkBST(validRoot) ? "Yes" : "No"));

        Node invalidRoot = new Node(4);
        invalidRoot.left = new Node(2);
        invalidRoot.right = new Node(6);
        invalidRoot.left.left = new Node(1);
        invalidRoot.left.right = new Node(5);
        System.out.println("Test 2 (Sai quy tắc): " + (checkBST(invalidRoot) ? "Yes" : "No"));
    }
}
