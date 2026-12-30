/* A binary tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = null;
        right = null;
    }
}
*/

class Solution {
    Node lca(Node root,int p , int q){
        if(root == null ) return null;
        if(root.data == p || root.data == q) return root;
        Node l = lca(root.left,p,q);
        Node r = lca(root.right,p,q);
        if(l!=null && r!=null) return root;
        return (l==null) ? r : l;
    }
    public void dfs(Node root,int a,int b, int lvl, int[] dis){
        if(root == null) return ;
        if(root.data == a) dis[0] = lvl;
        if(root.data == b) dis[1] = lvl;
        dfs(root.left,a,b,lvl+1,dis);
        dfs(root.right,a,b,lvl+1,dis);
    }
    public int findDist(Node root, int a, int b) {
        // code here
        Node LCA =lca(root,a,b);
        int [] dis = {0,0};
        dfs(LCA,a,b,0,dis);
        return dis[0]+dis[1];
    }
}