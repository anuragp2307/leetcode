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
    public void inorder(TreeNode root,ArrayList<TreeNode>arr){
        if(root==null) return;
        inorder(root.left,arr);
        arr.add(root);
        inorder(root.right,arr);
    }
    public TreeNode convertBST(TreeNode root) {
        ArrayList<TreeNode> arr= new ArrayList<>();
        inorder(root,arr);
        Collections.reverse(arr);
        int sum=0;
        for(int i=0;i<arr.size();i++){
            int data=arr.get(i).val;
            sum+=data;
            arr.get(i).val=sum;
           // sum+=data; jab khudki value na leni ho to ye wala line bdd m lete strictly greater than ho to
        }
        return root;
    
        
    }
}