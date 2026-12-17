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
    public List<List<Integer>> pathSum(TreeNode root, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curSub = new ArrayList<>();
        backtrack(root, t, curSub, ans, 0);
        return ans;
    }

    public void backtrack(TreeNode root, int t, List<Integer> curSub, List<List<Integer>> ans, int sum) {
        if (root == null) {
            return;
        }
        sum += root.val;
        curSub.add(root.val);
        if (root.left == null && root.right == null && sum == t) {
            ans.add(new ArrayList<>(curSub));
        } else {
            backtrack(root.left, t, curSub, ans, sum);
            backtrack(root.right, t, curSub, ans, sum);
        }

        curSub.remove(curSub.size() - 1);
        return;
    }
}