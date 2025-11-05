import java.util.StringJoiner;

/**
 * Main class for demonstrating Lab Work 1.4.
 * Implements all three levels of the task for Variant 1.
 */
public class LabWork4 {

    public static void main(String[] args) {
        System.out.println("Lab Work 1.4 | Variant 1");

        // --- Level 1 ---
        demoLevel1();

        // --- Level 2 ---
        demoLevel2();

        // --- Level 3 ---
        demoLevel3();
    }

    /**
     * Level 1: Shell Sort on an Array.
     * Sorts an array of Students by missed classes (ascending).
     */
    public static void demoLevel1() {
        System.out.println("\n--- LEVEL 1: Shell Sort (Array) ---");
        System.out.println("Sort by: Missed Classes (Ascending)");

        // 1. Create and initialize the array
        Student[] array = createTestArray();

        // 2. Print before sorting
        System.out.println("\nArray BEFORE sorting:");
        printArray(array, "missedClasses");

        // 3. Sort the array
        SortAlgorithms.shellSort(array);

        // 4. Print after sorting
        System.out.println("\nArray AFTER sorting:");
        printArray(array, "missedClasses");
    }

    /**
     * Level 2: Bubble Sort on a Singly Linked List.
     * Sorts by average grade (descending) AND missed classes (ascending).
     */
    public static void demoLevel2() {
        System.out.println("\n--- LEVEL 2: Bubble Sort (Singly Linked List) ---");
        System.out.println("Sort by: Average Grade (Descending), THEN Missed Classes (Ascending)");

        // 1. Create and initialize the list
        SinglyLinkedList list = createTestList();

        // 2. Print before sorting
        System.out.println("\nList BEFORE sorting:");
        list.printList("averageGrade");

        // 3. Sort the list
        list.bubbleSort();

        // 4. Print after sorting
        System.out.println("\nList AFTER sorting:");
        list.printList("averageGrade");
    }

    /**
     * Level 3: Top-Down Merge Sort on an Array.
     * Sorts an array of Students by missed classes (ascending).
     */
    public static void demoLevel3() {
        System.out.println("\n--- LEVEL 3: Merge Sort (Array) ---");
        System.out.println("Sort by: Missed Classes (Ascending)");

        // 1. Create and initialize the array
        Student[] array = createTestArray();

        // 2. Print before sorting
        System.out.println("\nArray BEFORE sorting:");
        printArray(array, "missedClasses");

        // 3. Sort the array
        SortAlgorithms.mergeSort(array);

        // 4. Print after sorting
        System.out.println("\nArray AFTER sorting:");
        printArray(array, "missedClasses");
    }

    // --- Helper functions for setup and printing ---

    /**
     * Creates a new array of students for testing.
     */
    private static Student[] createTestArray() {
        return new Student[]{
            new Student("Petrenko", "Petro", "IP-11", 85.5, 10),
            new Student("Ivanenko", "Ivan", "IP-12", 70.0, 5),
            new Student("Sydorenko", "Sydir", "IP-11", 92.0, 2),
            new Student("Romanova", "Maria", "IP-13", 92.0, 8),
            new Student("Koval", "Anna", "IP-12", 68.0, 12),
            new Student("Hrytsak", "Andriy", "IP-13", 92.0, 5)
        };
    }

    /**
     * Creates a new singly linked list of students for testing.
     */
    private static SinglyLinkedList createTestList() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(new Student("Petrenko", "Petro", "IP-11", 85.5, 10));
        list.add(new Student("Ivanenko", "Ivan", "IP-12", 70.0, 5));
        list.add(new Student("Sydorenko", "Sydir", "IP-11", 92.0, 2));
        list.add(new Student("Romanova", "Maria", "IP-13", 92.0, 8));
        list.add(new Student("Koval", "Anna", "IP-12", 68.0, 12));
        list.add(new Student("Hrytsak", "Andriy", "IP-13", 92.0, 5));
        return list;
    }

    /**
     * Prints the contents of a Student array.
     * Highlights the specified sort key.
     */
    private static void printArray(Student[] array, String keyField) {
        System.out.println("-------------------------------------------------------------------------");
        for (Student s : array) {
            String key;
            if (keyField.equals("missedClasses")) {
                key = "Key (Missed): " + s.missedClasses;
            } else {
                key = "Key (Grade): " + s.averageGrade;
            }
            System.out.printf("| %-20s | %s\n", key, s.toString());
        }
        System.out.println("-------------------------------------------------------------------------");
    }
}

/**
 * Represents the Student entity for Variant 1.
 * Fields: Surname, Name, Group, Average Grade, Missed Classes.
 */
class Student {
    String surname;
    String name;
    String group;
    double averageGrade;
    int missedClasses;

    public Student(String surname, String name, String group, double averageGrade, int missedClasses) {
        this.surname = surname;
        this.name = name;
        this.group = group;
        this.averageGrade = averageGrade;
        this.missedClasses = missedClasses;
    }

    @Override
    public String toString() {
        // Using StringJoiner for clean formatting
        StringJoiner sj = new StringJoiner(" | ");
        sj.add("Surname: " + surname);
        sj.add("Name: " + name);
        sj.add("Group: " + group);
        sj.add("Grade: " + averageGrade);
        sj.add("Missed: " + missedClasses);
        return sj.toString();
    }
}

/**
 * Contains static methods for sorting algorithms.
 */
class SortAlgorithms {

    /**
     * LEVEL 1: Shell Sort.
     * Sorts by missedClasses (ascending).
     */
    public static void shellSort(Student[] arr) {
        int n = arr.length;

        // Start with a large gap, then reduce the gap
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Do a gapped insertion sort for this gap size.
            for (int i = gap; i < n; i++) {
                // Save arr[i] in temp and make a hole at position i
                Student temp = arr[i];

                // Shift earlier gap-sorted elements up until the correct location for temp is found
                int j;
                for (j = i; j >= gap && arr[j - gap].missedClasses > temp.missedClasses; j -= gap) {
                    arr[j] = arr[j - gap];
                }

                // Put temp (the original arr[i]) in its correct location
                arr[j] = temp;
            }
        }
    }

    /**
     * LEVEL 3: Top-Down Merge Sort.
     * Sorts by missedClasses (ascending).
     */
    public static void mergeSort(Student[] a) {
        int n = a.length;
        if (n < 2) {
            return; // Already sorted
        }

        // 1. Divide
        int mid = n / 2;
        Student[] leftArray = new Student[mid];
        Student[] rightArray = new Student[n - mid];

        // Copy data to temp arrays
        System.arraycopy(a, 0, leftArray, 0, mid);
        System.arraycopy(a, mid, rightArray, 0, n - mid);

        // 2. Conquer (Recursive calls)
        mergeSort(leftArray);
        mergeSort(rightArray);

        // 3. Combine (Merge)
        merge(a, leftArray, rightArray);
    }

    /**
     * Helper method for mergeSort: merges two subarrays into one.
     */
    private static void merge(Student[] a, Student[] left, Student[] right) {
        int i = 0, j = 0, k = 0;
        int nL = left.length;
        int nR = right.length;

        // Compare elements from left and right arrays and merge
        while (i < nL && j < nR) {
            // Sort by missedClasses (ascending)
            if (left[i].missedClasses <= right[j].missedClasses) {
                a[k++] = left[i++];
            } else {
                a[k++] = right[j++];
            }
        }

        // Copy remaining elements of left[] if any
        while (i < nL) {
            a[k++] = left[i++];
        }

        // Copy remaining elements of right[] if any
        while (j < nR) {
            a[k++] = right[j++];
        }
    }
}

/**
 * LEVEL 2: Singly Linked List data structure.
 * Includes a built-in Bubble Sort method.
 */
class SinglyLinkedList {
    private Node head;

    /**
     * Inner class representing a node in the list.
     */
    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    public SinglyLinkedList() {
        this.head = null;
    }

    /**
     * Adds a new student to the front of the list.
     */
    public void add(Student student) {
        Node newNode = new Node(student);
        newNode.next = head;
        head = newNode;
    }

    /**
     * LEVEL 2: Bubble Sort for a Linked List.
     * Sorts by averageGrade (descending), then by missedClasses (ascending).
     * This implementation swaps the *data* inside the nodes, not the nodes themselves.
     */
    public void bubbleSort() {
        if (head == null) {
            return;
        }

        boolean wasSwapped;
        do {
            wasSwapped = false;
            Node current = head;
            while (current != null && current.next != null) {
                // Get the two students to compare
                Student s1 = current.data;
                Student s2 = current.next.data;
                
                boolean shouldSwap = false;

                // Criterion 1: Average Grade (Descending)
                if (s1.averageGrade < s2.averageGrade) {
                    shouldSwap = true;
                } 
                // Criterion 2: If grades are equal, check Missed Classes (Ascending)
                else if (s1.averageGrade == s2.averageGrade && s1.missedClasses > s2.missedClasses) {
                    shouldSwap = true;
                }

                if (shouldSwap) {
                    // Swap the data field of the nodes
                    current.data = s2;
                    current.next.data = s1;
                    wasSwapped = true;
                }
                
                current = current.next;
            }
        } while (wasSwapped);
    }

    /**
     * Prints the contents of the list.
     * Highlights the specified sort key.
     */
    public void printList(String keyField) {
        System.out.println("-------------------------------------------------------------------------");
        Node current = head;
        if (current == null) {
            System.out.println("| List is empty.");
        }
        while (current != null) {
            String key;
            if (keyField.equals("missedClasses")) {
                key = "Key (Missed): " + current.data.missedClasses;
            } else {
                key = "Key (Grade): " + current.data.averageGrade;
            }
            System.out.printf("| %-20s | %s\n", key, current.data.toString());
            current = current.next;
        }
        System.out.println("-------------------------------------------------------------------------");
    }
}