package com.logistics.routes;

import com.logistics.container.IContainer;

public class RouteManager implements IContainer {

    private Node head;
    private Node tail;

    public RouteManager() {
        head = null;
        tail = null;
    }

    public void add(String value) {
        Node node = new Node(value);

        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public boolean remove(String value) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.equals(value)) {

                if (temp.prev != null)
                    temp.prev.next = temp.next;
                else
                    head = temp.next;

                if (temp.next != null)
                    temp.next.prev = temp.prev;
                else
                    tail = temp.prev;

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void printRoutes() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
