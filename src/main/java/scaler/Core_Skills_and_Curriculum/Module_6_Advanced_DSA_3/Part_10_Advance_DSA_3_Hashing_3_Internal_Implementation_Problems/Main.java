import java.util.*;

class Pair{
  int key;
  int value;

  public Pair(int k, int v){
    this.key = k;
    this.value = v;
  }
}

class MyHashMap{
  LinkedList<Pair>[] buckets;
  int size;

  public MyHashMap(){
    buckets = new LinkedList[5];
    for(int i = 0; i < buckets.length; i++){
      buckets[i] = new LinkedList<>();
    }
    size = 0;
  }

  private int findWithInBucket(int key, LinkedList<Pair> ll){
    for(int i = 0;i < ll.size(); i++){
      if(ll.get(i).key == key){
        return i;
      }
    }
    return -1; //key is not present in the LinkedList
  }

  public void add(int key, int value){
    int bi = Math.abs(key) % buckets.length;
    int li = findWithInBucket(key, buckets[bi]);
    if(li == -1){
      //key is not present
      buckets[bi].add(new Pair(key, value));
      size++;
    }else{
      //key is already present, update the value
      buckets[bi].get(li).value = value;
    }
    double lambda = (double)size / buckets.length;
    if(lambda > 2.0){
      rehash();
    }
  }

  private void rehash(){
    LinkedList<Pair>[] ob = buckets;
    buckets = new LinkedList[2 * ob.length];
    for(int i = 0; i < buckets.length; i++){
      buckets[i] = new LinkedList<>();
    }

    size = 0;
    for(int bi = 0; bi < ob.length; bi++){
      LinkedList<Pair> ll = ob[bi];
      for(int j = 0; j < ll.size(); j++){
        add(ll.get(j).key, ll.get(j).value);
      }
    }
  }

  public boolean containsKey(int key){
    int bi = Math.abs(key) % buckets.length;
    int li = findWithInBucket(key, buckets[bi]);
    if(li == -1){
      //key is not present
      return false;
    }else{
      //key is already present
      return true;
    }
  }

  public int get(int key){
    int bi = Math.abs(key) % buckets.length;
    int li = findWithInBucket(key, buckets[bi]);
    if(li == -1){
      //key is not present
      return -1;
    }else{
      //key is already present
      return buckets[bi].get(li).value;
    }
  }

  public void remove(int key){
    int bi = Math.abs(key) % buckets.length;
    int li = findWithInBucket(key, buckets[bi]);
    if(li == -1){
      //do nothing
    }else{
      //key is present
      buckets[bi].remove(li);
      size--;
    }
  }

  public void printMyHashMap(){
    // System.out.print("[ ");
    for(int bi = 0; bi < buckets.length; bi++){
      LinkedList<Pair> ll = buckets[bi];
      for(int j = 0; j < ll.size(); j++){
        System.out.println("{ " + ll.get(j).key + " -> " + ll.get(j).value + " }, ");
      }
    }
    // System.out.println(" ]");
  }

  public int size(){
    return this.size;
  }

}


public class Main {
  public static void main(String[] args) {
    int[] arr = {-2, 4, 5, 7, 10, -2, 5, 20, 5 , 1};

    MyHashMap map = new MyHashMap();

    for(int i = 0; i < arr.length; i++){
      if(map.containsKey(arr[i])){
        int ov = map.get(arr[i]);
        map.add(arr[i], ov + 1);
      }else{
        map.add(arr[i], 1);
      }
    }

    System.out.println(map.size());
    map.printMyHashMap();

  }
}