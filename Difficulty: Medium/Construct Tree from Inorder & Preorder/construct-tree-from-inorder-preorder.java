/* Structure of a Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
     public static Node build(int preLo, int preHi, int inLo , int inHi, int inorder[], int preorder[]) {
        if(preLo>preHi || inLo>inHi) return null;
       int val = preorder[preLo];
       Node root = new Node(val);
       int r = -1;
       for(int i=inLo;i<=inHi;i++){ // locating root in inorder array
           if(inorder[i]==val){
               r=i;
               break;
           }
       }
       int count = r-inLo;
       root.left = build(preLo+1,preLo+count,inLo,r-1,inorder,preorder);
       root.right = build(preLo+count+1,preHi,r+1,inHi,inorder,preorder);
       return root;
    }
    public static Node buildTree(int inorder[], int preorder[]) {
        // code here
        int n = inorder.length;
        return build(0,n-1,0,n-1,inorder,preorder);
    }
}