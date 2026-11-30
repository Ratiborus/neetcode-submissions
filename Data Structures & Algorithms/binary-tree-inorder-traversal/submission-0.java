/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        trav(list, root);
        return list;
    }

    private void trav(List<Integer> list, TreeNode root) {
        if (root == null) {
            return;
        }
        trav(list, root.left);
        list.add(root.val);
        trav(list, root.right);
    }
}