/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null){
            return null;
        }
        Map<Node,Node> cloned = new HashMap<>();
        return dfs(node,cloned);
    }
    private Node dfs(Node current, Map<Node,Node> cloned){
        if(cloned.containsKey(current)){
            return cloned.get(current);
        }
        Node copy = new Node(current.val);
        cloned.put(current, copy);

        for(Node neighbor : current.neighbors){
            copy.neighbors.add(dfs(neighbor,cloned));
        }
        return copy;
    }
}
       









