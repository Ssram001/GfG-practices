/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public void dfs(Node root , ArrayList<Integer>ans) {
        //  code here
        if(root == null) return;
        
        dfs(root.left,ans);
        dfs(root.right,ans);
        ans.add(root.data);
    }
    // public ArrayList<Integer> preOrder(Node root) {
    //     //  code here
    //     ArrayList<Integer> ans = new ArrayList<>();
    //     dfs(root,ans);
    //     return ans;
    // }
    public ArrayList<Integer> postOrder(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        dfs(root,ans);
        return ans;
    }
}