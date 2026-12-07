package DsaQuestions.leetcode;

import java.util.HashMap;
import java.util.Map;

class Node{
    int val;
    Node next;
    Node random;

    Node (int val){
        this.val = val;
    }
}
public class CopyListWithRandomPoint {
    public static Node copyRandomList(Node head){
        if (head == null){
            return null;
        }
        Map<Node,Node> map = new HashMap<>();
        Node current = head;

        // create all new Node
        while (current != null){
            Node newNode = new Node(current.val);
            map.put(current,newNode);
            current = current.next;
        }

        // connect Next and random pointers
        current = head;
        while (current != null){
            Node copyNode = map.get(current);

            // copy next pointer
            copyNode.next = map.get(current.next);

            // copy random pointer
            copyNode.random = map.get(current.random);

            current = current.next;
        }

        // Return copied head
        return  map.get(head);
    }

    // Display linked list
    public static void display(Node head){
        Node current = head;
        while (current != null){
            System.out.print("[" + current.val + ",");
            if (current.random != null){
                System.out.print(current.random.val);
            }else {
                System.out.print("null");
            }
            System.out.print(']');
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // create original linked list
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        Node n4 = new Node(10);
        Node n5 = new Node(1);

        // connect next pointer
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // Connect random pointers
        n1.random = null;
        n2.random = n1;
        n3.random = n5;
        n4.random = n3;
        n5.random = n1;

        System.out.println("Original Linked List:");
        display(n1);

        // Copy linked list
        Node copiedHead = copyRandomList(n1);

        System.out.println("Copied Linked List:");
        display(copiedHead);
    }
}
