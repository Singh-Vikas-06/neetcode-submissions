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
        List<List<Integer>> arr = new ArrayList<>();
        if(root==null){
            return arr;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        List<Integer> ar = new ArrayList<>();
        while(!queue.isEmpty()){
            TreeNode temp = queue.poll();
            if(temp!=null){
                ar.add(temp.val);
                if(temp.left!=null){
                    queue.add(temp.left);
                }if(temp.right!=null){
                    queue.add(temp.right);
                }
            }else{
                arr.add(ar);
                ar = new ArrayList<>();
                if(!queue.isEmpty()){
                    queue.add(null);
                }
            }
        }
        return arr;
    }
}
