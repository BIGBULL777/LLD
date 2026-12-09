package com.LLD.LLDPractice.ThreadSafeLRU;

import java.util.concurrent.ConcurrentHashMap;

public class LRU {

    public ConcurrentHashMap<String, Node> cache = new ConcurrentHashMap<>();

    Node headNode = new Node("-1", -1L, null, null);
    Node tailNode = new Node("-1", 1L, null, null);

    int capacity;

    public LRU(int capacity) {
        this.capacity = capacity;
        this.cache = new ConcurrentHashMap<>(capacity);
        headNode.setNext(tailNode);
        tailNode.setPrev(headNode);
    }


    public synchronized Long get(String key) {

        Node node = cache.get(key);

        if (node == null) {
            return null;
        }

        removeNode(node);
        insertNewNodeAtTheEnd(node);

        return node.getValue();
    }

    public synchronized void put(String key, Long value) {
        Node existingNode = cache.get(key);

        if (existingNode != null) {
            existingNode.setValue(value);

            removeNode(existingNode);
            insertNewNodeAtTheEnd(existingNode);

            return;
        }
        if (cache.size() >= capacity) {
            Node nodeRemoved =  removeNodeFromHead();
            cache.remove(nodeRemoved.getKey());
        }
        Node node = new Node(key, value, null, null);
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
