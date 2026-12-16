package Leetcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public static Node cloneGraph(Node node) {

        if (node == null) {
            return null;
        }

        // map[old node] = new node
        Map<Node, Node> map = new HashMap<Node, Node>();

        Node clone = new Node(node.val);
        map.put(node, clone);

        // BFS
        Deque<Node> queue = new ArrayDeque<Node>();
        queue.add(node);

        while (!queue.isEmpty()) {
            Node curNode = queue.getFirst();
            queue.pollFirst();
            if (!map.containsKey(curNode)) {
                return null; // error
            }
            Node cloneNode = map.get(curNode);

            for (Node neighborNode : curNode.neighbors) {
                if (!map.containsKey(neighborNode)) {
                    Node newNode = new Node(neighborNode.val);
                    map.put(neighborNode, newNode);
                    cloneNode.neighbors.add(newNode);

                    queue.addLast(neighborNode);
                } else {
                    cloneNode.neighbors.add(map.get(neighborNode));
                }
            }
        }

        return clone;
    }

    public static void main(String[] args) {

        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);

        n1.neighbors = new ArrayList<Node>(List.of(n2, n4));
        n2.neighbors = new ArrayList<Node>(List.of(n1, n3));
        n3.neighbors = new ArrayList<Node>(List.of(n2, n4));
        n4.neighbors = new ArrayList<Node>(List.of(n1, n3));

        Node c1 = cloneGraph(n1);
        Deque<Node> queue = new ArrayDeque<>();
        Map<Node, Boolean> visited = new HashMap<>();
        queue.add(c1);
        visited.put(c1, true);

        while (!queue.isEmpty()) {
            Node node = queue.getFirst();
            queue.pollFirst();

            for (Node v : node.neighbors) {
                // System.out.printf("%d ", v.val);
                if (!visited.containsKey(v)) {
                    queue.add(v);
                    visited.put(v, true);
                }
            }
            System.out.println("");
        }
    }
}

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

    public Node(int _val, List<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
