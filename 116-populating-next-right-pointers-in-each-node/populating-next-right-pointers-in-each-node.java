/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null){
            return null;
        }
        Queue<Node>q=new LinkedList();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Node> li=new ArrayList();
            for(int i=0;i<size;i++){
                Node node=q.poll();
                li.add(node);
                if(node.left!=null){
                    q.add(node.left);
                }
                if(node.right!=null){
                    q.add(node.right);
                }
            }
            Node curr=li.get(0);
            for(int i=1;i<li.size();i++){
                curr.next=li.get(i);
                curr=li.get(i);
            }
            curr.next=null;
        }
        return root;
    }
}