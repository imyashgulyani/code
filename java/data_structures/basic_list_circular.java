import java.util.*;

public class basic_list_circular {

    // Node is now a nested class, so it cannot clash with other files in the folder
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Scanner ob = new Scanner(System.in);
    Node first = null, last = null;

    void createlist() {
        System.out.print("enter number of elements in list: ");
        int n = ob.nextInt();
        System.out.println("enter " + n + " numbers");
        for (int i = 0; i < n; i++) {
            System.out.print("enter number: ");
            Node NEW = new Node(ob.nextInt());
            if (first == null) {
                first = NEW;
            } else {
                last.next = NEW;
            }
            last = NEW;
        }
        if (last != null) {
            last.next = first; // make the list circular
        }
    }

    Node getlastnode() {
        if (first == null) {
            return null;
        }
        Node temp = first;
        while (temp.next != first) {
            temp = temp.next;
        }
        return temp;
    }

    void display() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        Node temp = first;
        while (temp.next != first) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.print(temp.data + " ");
    }

    void ins_beg() {
        System.out.print("enter number to be inserted at beginning: ");
        int a = ob.nextInt();
        Node NEW = new Node(a);
        if (first == null) {
            first = NEW;
            last = NEW;
            NEW.next = NEW;
        } else {
            NEW.next = first;
            first = NEW;
            last.next = first;
        }
    }

    void ins_end() {
        System.out.print("enter number to be inserted at end: ");
        int a = ob.nextInt();
        Node NEW = new Node(a);
        if (first == null) {
            first = NEW;
            last = NEW;
            NEW.next = NEW;
        } else {
            last.next = NEW;
            last = NEW;
            last.next = first;
        }
    }

    void ins_des() {
        System.out.print("enter number to be inserted at desired position: ");
        int a = ob.nextInt();
        System.out.print("enter position: ");
        int b = ob.nextInt();
        Node NEW = new Node(a);
        if (first == null || b <= 1) {
            // empty list or position 1 -> insert at beginning
            if (first == null) {
                first = NEW;
                last = NEW;
                NEW.next = NEW;
            } else {
                NEW.next = first;
                first = NEW;
                last.next = first;
            }
            return;
        }
        Node prev = first;
        for (int i = 1; i < b - 1 && prev != last; i++) {
            prev = prev.next;
        }
        NEW.next = prev.next;
        prev.next = NEW;
        if (prev == last) {
            last = NEW; // position was past the end
        }
    }

    void del_beg() {
        if (first == null) {
            System.out.print("list is empty");
            return;
        }
        if (first == last) {
            first = null;
            last = null;
        } else {
            first = first.next;
            last.next = first;
        }
    }

    void del_end() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        if (first == last) {
            first = null;
            last = null;
        } else {
            Node prev = first;
            while (prev.next != last) {
                prev = prev.next;
            }
            prev.next = first;
            last = prev;
        }
    }

    void del_des() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        System.out.print("enter position to be deleted: ");
        int a = ob.nextInt();
        if (a <= 1) {
            del_beg();
            return;
        }
        Node prev = first;
        for (int i = 1; i < a - 1 && prev.next != first; i++) {
            prev = prev.next;
        }
        Node target = prev.next;
        if (target == first) {
            System.out.print("position out of range");
            return;
        }
        prev.next = target.next;
        if (target == last) {
            last = prev;
        }
    }

    public static void main(String[] args) {
        basic_list_circular a = new basic_list_circular();
        a.createlist();
        a.display();
        // a.ins_beg();
        // a.display();
        // a.ins_end();
        // a.display();
        // a.ins_des();
        // a.display();
        System.out.println();
        a.del_beg();
        a.display();
        System.out.println();
        a.del_end();
        a.display();
        System.out.println();
        a.del_des();
        a.display();
        System.out.println();
    }
}
