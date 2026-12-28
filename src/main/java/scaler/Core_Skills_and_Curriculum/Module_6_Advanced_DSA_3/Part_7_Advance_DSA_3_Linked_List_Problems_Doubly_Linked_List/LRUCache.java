package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_7_Advance_DSA_3_Linked_List_Problems_Doubly_Linked_List;

import java.util.HashMap;

/*
Q1. LRU Cache
Solved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Design and implement a data structure for Least Recently Used (LRU) cache. It should support the following operations: get and set.

get(key) - Get the value (will always be positive) of the key if the key exists in the cache, otherwise return -1.
set(key, value) - Set or insert the value if the key is not already present. When the cache reaches its capacity, it should invalidate the least recently used item before inserting the new item.
The LRUCache will be initialized with an integer corresponding to its capacity. Capacity indicates the maximum number of unique keys it can hold at a time.

Definition of "least recently used" : An access to an item is defined as a get or a set operation of the item. "Least recently used" item is the one with the oldest access time.

NOTE: If you are using any global variables, make sure to clear them in the constructor.

Example :

Input :
         capacity = 2
         set(1, 10)
         set(5, 12)
         get(5)        returns 12
         get(1)        returns 10
         get(10)       returns -1
         set(6, 14)    this pushes out key = 5 as LRU is full.
         get(5)        returns -1
 */
class Node{
    int key;
    int value;
    Node prev;
    Node next;

    public Node(int k, int v){
        this.key = k;
        this.value = v;
        prev = null;
        next = null;
    }
}
public class LRUCache {
    public static void main(String[] args) {

        LRUCache lruCache = new LRUCache();

        lruCache.lruSolution(5);

    }

    int size;
    int cap;
    HashMap<Integer, Node> map;
    Node dh;
    Node dt;

    public void lruSolution(int capacity) {
        size = 0;
        cap = capacity;
        map = new HashMap<>();
        dh = new Node(-1, -1);
        dt = new Node(-1, -1);
        dh.next = dt;
        dt.prev = dh;
    }

    private void addBeforeTail(Node x){
        Node secondLast = dt.prev;
        secondLast.next = x;
        x.next = dt;
        dt.prev = x;
        x.prev = secondLast;
    }

    private void remove(Node x){
        x.prev.next = x.next;
        x.next.prev = x.prev;
        x.prev = null;
        x.next = null;
    }

    private void removeFromHead(){
        Node first = dh.next;
        dh.next = first.next;
        first.next.prev = dh;
        first.next = null;
        first.prev = null;
    }

    public int get(int key) {
        if(map.containsKey(key) == false){
            return -1;
        }else{
            Node x = map.get(key);
            remove(x);
            addBeforeTail(x);
            return x.value;
        }
    }

    public void set(int key, int value) {
        if(map.containsKey(key) == false){
            if(size < cap){
                Node x = new Node(key, value);
                map.put(key, x);
                addBeforeTail(x);
                size++;
            }else{
                //remove the least recently used item
                int rk = dh.next.key;
                map.remove(rk);
                removeFromHead();
                //add the new node
                Node x = new Node(key, value);
                map.put(key, x);
                addBeforeTail(x);
            }
        }else{
            Node x = map.get(key);
            x.value = value;
            remove(x);
            addBeforeTail(x);
        }
    }
}
