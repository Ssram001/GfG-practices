/* A Tree node
class Node {
    int data;
    Node left, right;

    Node(int x) {
        left = right = null;
        data = x;
    }
}*/

class Solution {
    public static void dfs(Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans, int sum){
        // if(root == null) return;
        // if(sum == 0){
        //     ArrayList<Integer> arr2 = new ArrayList<>();
        //     arr2.addAll(arr);
        //     ans.add(arr2);                                     // WRONG ALL
            
        // }
        
        // arr.add(root.data);
        // dfs(root.left,arr,ans,sum-root.data);
        // dfs(root.right,arr,ans,sum-root.data);
        // arr.remove(arr.size()-1);
        
        
        
        arr.add(root.data);
        // if current sum match add it
        if(sum == root.data){
            ans.add(new ArrayList<>(arr));
        }
        
        // continue searching children
        if(root.left != null) dfs(root.left,arr,ans,sum-root.data);
        if(root.right != null) dfs(root.right,arr,ans,sum-root.data);
        arr.remove(arr.size()-1);// backtrack
    }
    public ArrayList<ArrayList<Integer>> printPaths(Node root, int sum) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root,arr,ans,sum);
        return ans;
    }
}