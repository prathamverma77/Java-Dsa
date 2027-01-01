package phase4;

public class MaxDepthBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }

        int ans = 1+Math.max(maxDepth(root.left), maxDepth(root.right) );
        return ans ;
    }

    public static void main(String[] args) {
        // [3, 9, 20, null, null, 15, 7] -> 3
        TreeNode t1 = new TreeNode(3);
        t1.left = new TreeNode(9);
        t1.right = new TreeNode(20);
        t1.right.left = new TreeNode(15);
        t1.right.right = new TreeNode(7);
        System.out.println(maxDepth(t1)); // 3

        // [1, null, 2] -> 2
        TreeNode t2 = new TreeNode(1);
        t2.right = new TreeNode(2);
        System.out.println(maxDepth(t2)); // 2

        System.out.println(maxDepth(null));            // 0
        System.out.println(maxDepth(new TreeNode(1))); // 1
    }
}