package com.LinkedList;

public class BasicLinkedList {
    static class Node{
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        System.out.println("Trick 2");

        Node a = new Node(5);
        a.next = new Node(2);
        a.next.next = new Node(3);
        a.next.next.next = new Node(4);

        System.out.print(a.data + "->");
        System.out.print(a.next.data + "->");
        System.out.print(a.next.next.data + "->");
        System.out.println(a.next.next.next.data);
    }
}
