package Collections;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class CollectionsMaster {
    public static void main(String[] args) {
        // 1. ARRAYLIST
        List<Integer> list = new ArrayList<>();
        list.add(50);
        list.add(10);
        list.add(30);
        list.add(20);

        System.out.println("Array List :" + list);
        Collections.sort(list);
        System.out.println("Sorted: " + list);

        list.remove(Integer.valueOf(20));
        System.out.println("ArrayList: " + list);

        // 2. LINKEDLIST
        LinkedList<String> linked = new LinkedList<>();
        linked.add("Java");
        linked.add("Spring Boot");
        linked.addFirst("Programming");
        linked.addLast("MySQL");

        System.out.println("\nLinkedList: " + linked);

        // 3. VECTOR
        Vector<Integer> vector = new Vector<>();
        vector.add(100);
        vector.add(200);
        vector.add(300);

        System.out.println("\nVector: " + vector);

        // 4. STACK

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("\nStack: " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());


        // 5. HASHSET
        Set<Integer> hashSet = new HashSet<>();
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(10);
        hashSet.add(30);

        System.out.println("\nHashSet: " + hashSet);

        // 6. LINKEDHASHSET
        Set<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("Java");
        linkedSet.add("Python");
        linkedSet.add("C++");

        System.out.println("\nLinkedHashSet: " + linkedSet);

        // 7. TREESET
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(40);
        treeSet.add(20);

        System.out.println("\nTreeSet: " + treeSet);

        // 8. HASHMAP
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Kartik");
        map.put(102, "Rahul");
        map.put(103, "Aman");

        System.out.println("\nHashMap: " + map);

        // Traversing Map
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );
        }


        // 9. LINKEDHASHMAP
        Map<Integer, String> linkedMap = new LinkedHashMap<>();
        linkedMap.put(1, "Java");
        linkedMap.put(2, "Spring");
        linkedMap.put(3, "Hibernate");

        System.out.println("\nLinkedHashMap: " + linkedMap);


        // 10. TREEMAP
        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(30, "C++");
        treeMap.put(10, "Java");
        treeMap.put(20, "Python");

        System.out.println("\nTreeMap: " + treeMap);


        // 11. PRIORITY QUEUE
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(50);
        pq.add(10);
        pq.add(30);
        pq.add(20);

        System.out.println("\nPriorityQueue:");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }

        // 12. ARRAYDEQUE
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);

        System.out.println("\nDeque: " + deque);


        // 13. QUEUE
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(100);
        queue.offer(200);
        queue.offer(300);

        System.out.println("\nQueue: " + queue);
        System.out.println("Poll: " + queue.poll());


        // 14. FREQUENCY COUNT USING HASHMAP
        int[] arr = {1, 2, 3, 2, 1, 1, 4};

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(
                    num,
                    frequency.getOrDefault(num, 0) + 1
            );
        }
        System.out.println("\nFrequency: " + frequency);


        // 15. REMOVE DUPLICATES
        List<Integer> numbers =
                Arrays.asList(1, 2, 2, 3, 3, 4);

        Set<Integer> unique = new LinkedHashSet<>(numbers);

        System.out.println("\nUnique: " + unique);

        // 16. SORTING USING COMPARATOR
        List<String> names = new ArrayList<>(
                Arrays.asList("Kartik", "Aman", "Rahul")
        );

        names.sort(Comparator.naturalOrder());

        System.out.println("\nSorted Names: " + names);

        // 17. THREAD-SAFE COLLECTION
        List<Integer> safeList =
                new CopyOnWriteArrayList<>();

        safeList.add(100);
        safeList.add(200);

        System.out.println("\nThread Safe List: " + safeList);




    }
}
