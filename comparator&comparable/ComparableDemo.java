import java.util.*;

class Student implements Comparable<Student> {
    int rollNo;
    String name;
    float marks;

    Student(int rollNo, String name, float marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Natural ordering: by rollNo
    @Override
    public int compareTo(Student other) {
        return this.rollNo - other.rollNo; //instance variable - 
    }
    
    @Override
    public String toString() {
        return rollNo + " " + name + " " + marks;
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(3, "Alice", 88));
        list.add(new Student(1, "Bob", 92));
        list.add(new Student(2, "Charlie", 85));

        // Sort by rollNo (natural order)
        Collections.sort(list);

        System.out.println("Sorted by RollNo (Comparable):");
        System.out.println(list);
    }
}
// When you do this:

// Collections.sort(listOfStudents);


// Java’s Collections.sort() method needs to know how to compare two Student objects.

// Since you didn’t pass a Comparator, it will assume your Student class itself knows how to compare.

// That’s only possible if Student implements Comparable<Student> and overrides compareTo().

// 2. What happens internally

// Collections.sort() uses TimSort (a sorting algorithm).

// During sorting, TimSort repeatedly compares pairs of elements in the list.

// For each comparison, it implicitly calls:

// student1.compareTo(student2);


// Inside your compareTo(), you wrote:

// return this.rollNo - other.rollNo;


// Here this refers to the current Student object (student1 in this call).

// other refers to the second Student object (student2).