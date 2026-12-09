package com.LLD.LLDPractice.ThreadSafeLRU;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

public class LRU {

    public final ConcurrentHashMap<String, Node> cache = new ConcurrentHashMap<>();

    final Node headNode = new Node("-1", -1L, null, null, null);
    final Node tailNode = new Node("-1", 1L, null, null, null);

    int capacity;

    public LRU(int capacity) {
        this.capacity = capacity;
        headNode.setNext(tailNode);
        tailNode.setPrev(headNode);
    }


    public synchronized Long get(String key) {

        Node node = cache.get(key);

        if (node == null) {
            return null;
        }
        if (node.getExpiresAt().before(new Date())) {
            removeNode(node);
            cache.remove(key);
            return -1L;
        }
        removeNode(node);
        insertNewNodeAtTheEnd(node);

        return node.getValue();
    }

    public synchronized void put(String key, Long value, Date expiresAt) {
        Node existingNode = cache.get(key);

        if (existingNode != null) {
            existingNode.setValue(value);
            existingNode.setExpiresAt(expiresAt);

            removeNode(existingNode);
            insertNewNodeAtTheEnd(existingNode);

            return;
        }
        if (cache.size() >= capacity) {
            Node nodeRemoved = removeNodeFromHead();
            cache.remove(nodeRemoved.getKey());
        }
        Node node = new Node(key, value, null, null, expiresAt);
        cache.put(key, node);
        insertNewNodeAtTheEnd(node);
    }

    private void insertNewNodeAtTheEnd(Node node) {
        node.setPrev(tailNode.getPrev());
        tailNode.getPrev().setNext(node);
        node.setNext(tailNode);
        tailNode.setPrev(node);
    }

    private Node removeNodeFromHead() {
        Node nodeToBeRemoved = headNode.getNext();
        headNode.setNext(nodeToBeRemoved.getNext());
        nodeToBeRemoved.getNext().setPrev(headNode);
        return nodeToBeRemoved;
    }

    private void removeNode(Node node) {
        node.getPrev().setNext(node.getNext());
        node.getNext().setPrev(node.getPrev());
    }
}
