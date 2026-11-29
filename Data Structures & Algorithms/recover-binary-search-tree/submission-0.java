class Solution {
    TreeNode prev = null;
    TreeNode first = null;
    TreeNode second = null;
    public void recoverTree(TreeNode root) {
        //inorder traversal to identify the error nodes
        inOrder(root);
        //swapping error nodes
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
    void inOrder(TreeNode root){
        if(root==null) return;
        inOrder(root.left);
        if(prev!=null && prev.val>root.val){
            //1st inversion
            if(first==null){
                first = prev;
            }
            //second will change everytime so eventually when there is 2nd error it will handle it out itself
            second = root;
        }
        //change prev to carry the iteration
        prev = root;
        inOrder(root.right);
    }
}