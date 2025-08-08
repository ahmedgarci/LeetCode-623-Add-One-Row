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
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if(depth == 1){
            TreeNode newRoot = new TreeNode(val);
            newRoot.left = root;
            return newRoot;
        }
        Queue<TreeNode> q  =new LinkedList<>();
        q.offer(root);
        int level=1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i < size ; i++){
                TreeNode node = q.poll();
                if(level+1 == depth){
                    AddNode(node,val);
                }
                if(node.left != null){q.offer(node.left);}
                if(node.right != null){q.offer(node.right);}
            }
            level++;
            if(level >= depth){break;}
        }
        return root;

    }

    public void AddNode(TreeNode parent, int val) {
    TreeNode newLeft = new TreeNode(val);
    TreeNode newRight = new TreeNode(val);
    newLeft.left = parent.left;
    newRight.right = parent.right;
    parent.left = newLeft;
    parent.right = newRight;
}

}