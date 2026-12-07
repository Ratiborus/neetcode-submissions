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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        Deque<TreeNode> q = new ArrayDeque<TreeNode>();
        q.add(root);
        int cnt = 1;
        while(q.size() != 0) {
            int tmpCnt = 0;
            TreeNode last = null;
            while(cnt != 0) {
                last = q.remove();
                cnt--;
                if (last.left != null) {
                    q.add(last.left);
                    tmpCnt++;
                }
                if (last.right != null) {
                    q.add(last.right);
                    tmpCnt++;
                }
            }
            list.add(last.val);
            cnt = tmpCnt;
        }
        return list;
    }
}
