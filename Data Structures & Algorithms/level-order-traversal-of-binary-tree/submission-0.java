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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        Deque<TreeNode> q = new ArrayDeque<TreeNode>();
        q.add(root);
        int cnt = 1;
        while(q.size() != 0) {
            List<Integer> nest = new ArrayList<>();
            int tmpCnt = 0;
            while (cnt != 0) {
                cnt--;
                TreeNode node = q.remove();
                if (node.left != null) {
                    q.add(node.left);
                    tmpCnt++;
                }
                if (node.right != null) {
                    q.add(node.right);
                    tmpCnt++;
                }
                nest.add(node.val);
            }
            cnt = tmpCnt;
            list.add(nest);
        }
        return list;
    }
}
