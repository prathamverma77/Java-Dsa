package phase4;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePreorderTraversal {
    

    static class TreeNode{
        int val;
        TreeNode left,right;
        TreeNode(int val) {this.val = val;}
    }

    public static List<Integer> preorderTraversal(TreeNode root){
        List<Integer> result = new ArrayList<>();
        traverse(root,result);
        return result;
    }

    private static void traverse(TreeNode node, List<Integer> result){
        if(node == null) return;
        result.add(node.val);//current
        traverse(node.left, result);
        traverse(node.right, result);
    }

    public static void main(String[] args) {
        // [1, null, 2, 3] -> [1, 2, 3]
        TreeNode t1 = new TreeNode(1);
        t1.right = new TreeNode(2);
        t1.right.left = new TreeNode(3);
        System.out.println(preorderTraversal(t1)); // [1, 2, 3]

        // [1, 2, 3, 4, 5] -> [1, 2, 4, 5, 3]
        TreeNode t2 = new TreeNode(1);
        t2.left = new TreeNode(2);
        t2.right = new TreeNode(3);
        t2.left.left = new TreeNode(4);
        t2.left.right = new TreeNode(5);
        System.out.println(preorderTraversal(t2)); // [1, 2, 4, 5, 3]

        System.out.println(preorderTraversal(null));            // []
        System.out.println(preorderTraversal(new TreeNode(7))); // [7]
    }
}
