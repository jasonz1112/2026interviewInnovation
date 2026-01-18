import java.util.*;

public class A3lrucache {
    // doubly linked list + hashmap
    // insert in head (most recent), delete in tail (least recent)

    private class Node {
        int key, value;
        Node prev, next;
        Node (int k, int v) {
            this.key = k;
            this.value = v;
        }
        Node() {
            this(0,0);
        }
    }


    private int capacity, count;
    private Map<Integer, Node> map;
    private Node head, tail;

    public A3lrucache(int capacity) {
        this.capacity = capacity;
        this.count = 0;
        map = new HashMap<>();
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
    }



    public int get(int key) {
        // check whether it's in map
        Node n = map.get(key);
        // not found
        if (n == null) {
            return -1;
        }
        else {
            // move it to head
            update(n);
            return n.value;
        }
    }


    public void put(int key, int value) {
        // check whether it's in map
        Node n = map.get(key);
        // not in map, create new entry and move it to head
        if (n == null) {
            n = new Node(key, value);
            map.put(key, n);
            add(n);
            count++;
        }
        // found it - just overwrite the map and update
        else {
            n.value = value;
            update(n);
        }

        // exceed capacity, remove the node from tail
        if (count > capacity) {
            Node toDel = tail.prev;
            remove(toDel);
            map.remove(toDel.key);
            count--;
        }

    }

    // move a particular node to head - done by 1st remove, then add
    private void update(Node node) {
        remove(node);
        add(node);
    }

    // add a new node to head
    private void add(Node node) {
        // a new node should always be added to head
        // save head.next
        Node next = head.next;
        // update head.next
        head.next = node;

        // update node
        node.prev = head;
        node.next = next;

        // update next.prev
        next.prev = node;
    }


    // remove a node
    private void remove(Node node) {
        // save both prev and next of node
        Node pre = node.prev;
        Node next = node.next;
        // set pre.next become the next node, instead of the given node
        pre.next = next;
        next.prev = pre;
    }


    public static void main(String[] args) {

        A3lrucache lrucache = new A3lrucache(2);
        lrucache.put(1,1);
        lrucache.put(2,2);
        System.out.println("expect 1: " + lrucache.get(1));
        lrucache.put(3,3);
        System.out.println("expect -1: " + lrucache.get(2));
        lrucache.put(4,4);
        System.out.println("expect -1: " + lrucache.get(1));
        System.out.println("expect 3: " + lrucache.get(3));
        System.out.println("expect 4: " + lrucache.get(4));
    }

}
