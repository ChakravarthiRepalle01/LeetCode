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
        ArrayList<TreeNode> nodes = new ArrayList<TreeNode>();

        inOrder(root , nodes);

        TreeNode node1 = null;
        TreeNode node2 = null;
    
        for(int i = 1 ; i<nodes.size() ; i++) {
            if(nodes.get(i-1).val > nodes.get(i).val) {
                if(node1 == null) node1 = nodes.get(i-1);
                node2 = nodes.get(i);
            }
        }

        int temp = node1.val;
        node1.val = node2.val;
        node2.val = temp;
    }

    public static void inOrder(TreeNode root, ArrayList<TreeNode> nodes) {

        if(root == null) return;

        inOrder(root.left , nodes);
        nodes.add(root);
        inOrder(root.right , nodes);
    }

}