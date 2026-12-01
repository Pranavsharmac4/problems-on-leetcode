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
    public int maxDepth(Node root) {
        if(root == null) return 0;

        int maximum = 0;

        for(Node child : root.children) {
            maximum = Math.max(maximum, maxDepth(child));
        }

        return 1 + maximum;
    }
}