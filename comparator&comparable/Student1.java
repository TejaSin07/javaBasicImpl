
import java.util.*;

class student1 {
    int rollNo;
    String name;
    float marks;

    student1(int rollNo, String name, float marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + " " + name + " " + marks;
    }
}

// Comparator for marks
class MarksComparator implements Comparator<student1> {
    public int compare(student1 s1, student1 s2) {
        return Float.compare(s1.marks, s2.marks);
    }
}

// Comparator for name
class NameComparator implements Comparator<student1> {
    public int compare(student1 s1, student1 s2) {
        return s1.name.compareTo(s2.name);
    }
}

class Demo {
    public static void main(String[] args) {
        List<student1> list = new ArrayList<>();
        list.add(new student1(3, "Alice", 88));
        list.add(new student1(1, "Bob", 92));
        list.add(new student1(2, "Charlie", 85));

        // Sort by marks
        Collections.sort(list, new MarksComparator());
        System.out.println("Sorted by Marks (Comparator):");
        System.out.println(list);

        // Sort by name
        Collections.sort(list, new NameComparator());
        System.out.println("Sorted by Name (Comparator):");
        System.out.println(list);
    }
}