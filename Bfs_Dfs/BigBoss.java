
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BigBoss {

    static class Node {
        int value;
        Node left, right;

        Node(int v) {
            value = v;
        }
    }

    static class Pair {
        Node node;
        int level;

        Pair(Node n, int l) {
            node = n;
            level = l;
        }
    }

    // BFS
    public static void main(String[] args) {

        Queue<Node> q = new LinkedList<>();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        q.add(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.println(curr.value);
            if (curr.left != null) {
                q.add(curr.left);
            }
            if (curr.right != null) {
                q.add(curr.right);
            }
        }

        // DFS

        Stack<Node> s = new Stack<>();
        s.push(root);

        while (!s.isEmpty()) {
            Node curr = s.pop();
            System.out.println(curr.value);

            if (curr.right != null) {
                s.push(curr.right);
            }
            if (curr.left != null) {
                s.push(curr.left);
            }

        }

        // DLS

        Stack<Pair> st = new Stack<>();
        st.push(new Pair(root, 0));
        int limit = 1;

        while (!st.isEmpty()) {
            Pair curr = st.pop();
            System.out.println(curr.node.value);
            if (curr.level < limit) {
                if (curr.node.right != null) {
                    st.push(new Pair(curr.node.right, curr.level + 1));
                }
            }
            if (curr.level < limit) {
                if (curr.node.left != null) {
                    st.push(new Pair(curr.node.left, curr.level + 1));
                }
            }
        }

    }

}
