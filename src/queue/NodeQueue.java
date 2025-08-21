package queue;

import org.w3c.dom.Node;

import javax.xml.crypto.Data;
import java.util.NoSuchElementException;

// src/queue/NodeQueue.java

import java.util.NoSuchElementException;

/**
 * An implementation of a queue as a linked list.
 */
public class NodeQueue implements QueueI {
    private int currentSize;
    private Node head;
    private Node tail;

    class Node {
        public Object data;
        public Node next;

        public Node(Object data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    public NodeQueue() {
        this.currentSize = 0;
        this.head = null;
        this.tail = null;
    }

    @Override
    public void enqueue(Object element) {
        Node newNode = new Node(element, null);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        currentSize++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queuen er tom");
        }
        Object removed = head.data;
        head = head.next;
        currentSize--;
        if (isEmpty()) {
            tail = null;
        }
        return removed;
    }

    @Override
    public int size() {
        return currentSize;
    }

    @Override
    public boolean isEmpty() {
        return currentSize == 0;
    }
}