/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int item){
        data = item;
        left = right = null;
    }
}*/

class Solution {
    // public void dfs(Node root , ArrayList<Integer>ans) {
    //     //  code here
    //     if(root == null) return;
        
    //     dfs(root.left,ans);
    //     ans.add(root.data);
    //     dfs(root.right,ans);
    // }
    // // public ArrayList<Integer> preOrder(Node root) {
    // //     //  code here
    // //     ArrayList<Integer> ans = new ArrayList<>();
    // //     dfs(root,ans);
    // //     return ans;
    // // }
    // public ArrayList<Integer> inOrder(Node root) {
    //     // code here
    //     ArrayList<Integer> ans = new ArrayList<>();
    //     dfs(root,ans);
    //     return ans;
    
    
    
    


    public ArrayList<Integer> inOrder(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        Node curr = root;
        while(st.size()>0 || curr != null){
            if(curr != null){
                if(curr.left != null){
                    st.push(curr);
                    curr = curr.left;
                }
                else{
                    ans.add(curr.data);
                    curr = curr.right;
                }
            }
            else{
                Node top = st.pop();
                ans.add(top.data);
                curr = top.right;
            }
        }
        
        return ans;
        
    }
}