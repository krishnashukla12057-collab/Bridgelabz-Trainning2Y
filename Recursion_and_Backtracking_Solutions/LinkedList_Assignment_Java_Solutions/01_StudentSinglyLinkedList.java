import java.util.*;

public class StudentSinglyLinkedList {
    static class Student {
        int roll, age;
        String name, grade;
        Student next;
        Student(int roll, String name, int age, String grade) {
            this.roll = roll; this.name = name; this.age = age; this.grade = grade;
        }
        public String toString() {
            return "Roll: " + roll + ", Name: " + name + ", Age: " + age + ", Grade: " + grade;
        }
    }

    Student head;

    void addAtBeginning(int roll, String name, int age, String grade) {
        Student n = new Student(roll, name, age, grade);
        n.next = head; head = n;
    }

    void addAtEnd(int roll, String name, int age, String grade) {
        Student n = new Student(roll, name, age, grade);
        if (head == null) { head = n; return; }
        Student cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = n;
    }

    void addAtPosition(int position, int roll, String name, int age, String grade) {
        if (position < 1) throw new IllegalArgumentException("Position starts from 1");
        if (position == 1) { addAtBeginning(roll, name, age, grade); return; }
        Student cur = head;
        for (int i = 1; cur != null && i < position - 1; i++) cur = cur.next;
        if (cur == null) throw new IndexOutOfBoundsException("Invalid position");
        Student n = new Student(roll, name, age, grade);
        n.next = cur.next; cur.next = n;
    }

    boolean deleteByRoll(int roll) {
        if (head == null) return false;
        if (head.roll == roll) { head = head.next; return true; }
        Student cur = head;
        while (cur.next != null && cur.next.roll != roll) cur = cur.next;
        if (cur.next == null) return false;
        cur.next = cur.next.next; return true;
    }

    Student search(int roll) {
        for (Student cur = head; cur != null; cur = cur.next)
            if (cur.roll == roll) return cur;
        return null;
    }

    boolean updateGrade(int roll, String grade) {
        Student s = search(roll);
        if (s == null) return false;
        s.grade = grade; return true;
    }

    void display() {
        for (Student cur = head; cur != null; cur = cur.next) System.out.println(cur);
    }

    public static void main(String[] args) {
        StudentSinglyLinkedList list = new StudentSinglyLinkedList();
        list.addAtEnd(101, "Aman", 20, "A");
        list.addAtBeginning(100, "Riya", 19, "B");
        list.addAtPosition(2, 102, "Karan", 20, "A+");
        list.display();
        list.updateGrade(100, "A");
        System.out.println("Search 100: " + list.search(100));
        list.deleteByRoll(102);
        System.out.println("After deletion:"); list.display();
    }
}
