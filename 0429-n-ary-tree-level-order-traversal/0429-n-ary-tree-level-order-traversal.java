/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
     List<List<Integer>>fl = new ArrayList<>();
       Queue<Node>q = new LinkedList<>();
       if(root == null){
         return fl;
       } 
       q.offer(root);

       while(q.isEmpty() == false){
         int size = q.size();
         List<Integer>cl = new ArrayList<>();

         while(size != 0){
            Node front = q.poll();
            cl.add(front.val);
            for (Node child : front.children) {
                q.offer(child);
            }

             size--;
         }
         fl.add(cl);
       }
       return fl;   
    }
}