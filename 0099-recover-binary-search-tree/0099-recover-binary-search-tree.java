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
    public void recoverTree(TreeNode root) {

        TreeNode nodes[] = new TreeNode[3];

        inOrder(root , nodes);

        int temp = nodes[0].val;
        nodes[0].val = nodes[1].val;
        nodes[1].val = temp;
    }

    public static void inOrder(TreeNode root, TreeNode nodes[]) {

        if(root == null) return;

        inOrder(root.left , nodes);

        if(nodes[2] != null && nodes[2].val > root.val) {
            if(nodes[0] == null) {
                nodes[0] = nodes[2];
            }
            nodes[1] = root;
        }
        nodes[2] = root;

        inOrder(root.right , nodes);
    }

}