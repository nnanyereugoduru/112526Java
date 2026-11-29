import java.util.ArrayList;


public class practicePriorityQue {
     public static void main(String[] args) {
    Patient patient1 = new Patient("Jamal", 2);
    Patient patient2 = new Patient("Chandra", 1);
    Patient patient3 = new Patient("Tim", 5); // Create Tim with priority 5
    Patient patient4 = new Patient("Cindy", 7);
    
    MyPriorityQueue<Patient> priorityQueue 
      = new MyPriorityQueue<>();
    priorityQueue.enqueue(patient1);
    priorityQueue.enqueue(patient2);
    priorityQueue.enqueue(patient3);
    priorityQueue.enqueue(patient4); // Enqueue patient4
    
    while (priorityQueue.getSize() > 0) 
      System.out.print(priorityQueue.dequeue() + " ");
  }
  
  static class Patient implements Comparable<Patient> {
    private String name;
    private int priority;
    
    public Patient(String name, int priority) {
      this.name = name;
      this.priority = priority;
    }
    
    @Override
    public String toString() {
      return name + "(priority:" + priority + ")";
    }
    
    @Override
    public int compareTo(Patient o) {
      return this.priority - o.priority;
    }
  }
    
}
class MyPriorityQueue<E extends Comparable<E>> {
    private ArrayList<E> list = new ArrayList<>();

    public void enqueue(E e) {
        list.add(e);
    }

    public E dequeue() {
        if (list.isEmpty()) {
            return null;
        }
        E max = list.get(0);
        for (E item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        list.remove(max);
        return max;
    }

    public int getSize() {
        return list.size();
    }

    @Override
    public String toString() {
        return "PriorityQueue: " + list.toString();
    }
}
