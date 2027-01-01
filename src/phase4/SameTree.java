package phase4;

public class SameTree {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        //base case 
        if(p == null && q == null){
            return true;
        }
        if(p == null || q == null){
            return false;
        }

        if(p.val != q.val){
            return false;
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);    
    }

    public static void main(String[] args) {
        // [1, 2, 3] vs [1, 2, 3] -> true
        TreeNode p1 = new TreeNode(1);
        p1.left = new TreeNode(2);
        p1.right = new TreeNode(3);
        TreeNode q1 = new TreeNode(1);
        q1.left = new TreeNode(2);
        q1.right = new TreeNode(3);
        System.out.println(isSameTree(p1, q1)); // true

        // [1, 2] vs [1, null, 2] -> false
        TreeNode p2 = new TreeNode(1);
        p2.left = new TreeNode(2);
        TreeNode q2 = new TreeNode(1);
        q2.right = new TreeNode(2);
        System.out.println(isSameTree(p2, q2)); // false

        // [1, 2, 1] vs [1, 1, 2] -> false
        TreeNode p3 = new TreeNode(1);
        p3.left = new TreeNode(2);
        p3.right = new TreeNode(1);
        TreeNode q3 = new TreeNode(1);
        q3.left = new TreeNode(1);
        q3.right = new TreeNode(2);
        System.out.println(isSameTree(p3, q3)); // false

        System.out.println(isSameTree(null, null));              // true
        System.out.println(isSameTree(new TreeNode(1), null));   // false
    }
}