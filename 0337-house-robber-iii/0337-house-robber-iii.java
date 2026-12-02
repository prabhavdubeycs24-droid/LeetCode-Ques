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
    static HashMap<TreeNode,Integer> map ;
    public static int helper(TreeNode root){
        if(map.containsKey(root)){
            return map.get(root);
        }
        int skip = helper(root.left)+helper(root.right);
        int pick = root.val;
        if(root.left!=null){
            if(root.left.left!=null){
                pick = pick + helper(root.left.left);
            }
            if(root.left.right!=null){
                pick = pick + helper(root.left.right);
            }
            
        }
        if(root.right!=null){
            if(root.right.left!=null){
                pick = pick + helper(root.right.left);
            }
            if(root.right.right!=null){
                pick = pick + helper(root.right.right);
            }
        }
        map.put(root,Math.max(skip,pick));
        return Math.max(skip,pick);
    }
    public int rob(TreeNode root) {
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return root.val;
        }
        map = new HashMap<>();
        map.put(null,0);
        return helper(root);
    }
}