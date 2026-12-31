package phase4;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreeInorderTraversal {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        traverse(root, result);
        return result;
        
    }

    private static void traverse(TreeNode node, List<Integer> result){
        //basecase
        if(node == null) return;

        traverse(node.left, result);
        result.add(node.val);
        traverse(node.right, result);
    }

    public static void main(String[] args) {
        // [1, null, 2, 3] -> [1, 3, 2]
        TreeNode t1 = new TreeNode(1);
        t1.right = new TreeNode(2);
        t1.right.left = new TreeNode(3);
        System.out.println(inorderTraversal(t1)); // [1, 3, 2]

        // [1, 2, 3, 4, 5] -> [4, 2, 5, 1, 3]
        TreeNode t2 = new TreeNode(1);
        t2.left = new TreeNode(2);
        t2.right = new TreeNode(3);
        t2.left.left = new TreeNode(4);
        t2.left.right = new TreeNode(5);
        System.out.println(inorderTraversal(t2)); // [4, 2, 5, 1, 3]

        System.out.println(inorderTraversal(null));            // []
        System.out.println(inorderTraversal(new TreeNode(7))); // [7]
    }
}
