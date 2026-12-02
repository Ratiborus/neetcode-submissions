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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        fill(root, list, k);
        return list.get(k -1);
    }

    private void fill(TreeNode root, List<Integer> list, int k) {
        if (root == null) {
            return;
        }
        fill(root.left, list, k);
        k--;
        list.add(root.val);
        fill(root.right, list, k);
    }
}
