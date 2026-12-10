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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return construct(inorder, postorder,postorder.length-1,0,inorder.length-1);
    }
    public TreeNode construct(int[] inorder, int[] postorder,int postIndex,int inStart, int inEnd){
        if(inStart > inEnd){
            return null;
        }
        TreeNode root = new TreeNode(postorder[postIndex]);
        int i = inStart;
        while(inorder[i] != root.val){
            i++;
        }
        int leftSize = i - inStart;
        root.right = construct(inorder,postorder,postIndex-1,i+1,inEnd);
        root.left = construct(inorder, postorder,postIndex-(inEnd-i)-1,inStart,i-1);
        return root;
        
    }
}