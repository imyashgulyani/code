import java.util.*;

class node {
    int data;
    node next;
    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class basic_list {
    Scanner ob = new Scanner(System.in);
    node first = null, NEW, last;

    void createlist() {
        System.out.print("enter number of elements in list");
        int n = ob.nextInt();
        System.out.print("enter " + n + " numbers");
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print("enter number");
            System.out.println();
            NEW = new node(ob.nextInt());
            if (first == null) {
                first = NEW;
            } else {
                last.next = NEW;
            }
            last = NEW;
        }
        if (last != null) {
            last.next = null;
        }
    }

    void disp() {
        node temp = first;
        if (temp == null) {
            System.out.print("list is empty");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    node getnode() {
        if (first == null) {
            return null;
        }
        node temp = first;
        while (temp.next != null) {
            temp = temp.next;
        }
        return temp;
    }

    int sum() {
        int sum = 0;
        node temp = first;
        while (temp != null) {
            sum = sum + temp.data;
            temp = temp.next;
        }
        return sum;
    }

    void largest_smallest() {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        node temp = first;
        if (temp == null) {
            System.out.print("list is empty");
            return;
        }
        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            if (temp.data < min) {
                min = temp.data;
            }
            temp = temp.next;
        }
        System.out.println();
        System.out.println("maximum value is =" + max);
        System.out.println("minimum value is =" + min);
    }

    void count_even_odd() {
        int count_even = 0;
        int count_odd = 0;
        node temp = first;
        while (temp != null) {
            if (temp.data % 2 == 0) {
                count_even++;
            } else {
                count_odd++;
            }
            temp = temp.next;
        }
        System.out.println("count of even number is  =" + count_even);
        System.out.println("count of odd number is =" + count_odd);
    }

    void add_even_odd() {
        int sum_even = 0;
        int sum_odd = 0;
        node temp = first;
        while (temp != null) {
            if (temp.data % 2 == 0) {
                sum_even = sum_even + temp.data;
            } else {
                sum_odd = sum_odd + temp.data;
            }
            temp = temp.next;
        }
        System.out.println("addition of even elements is =" + sum_even);
        System.out.println("addition of odd elements is =" + sum_odd);
    }

    void reverse() {
        node prevnode, temp, nextnode;
        prevnode = null;
        temp = first;
        while (temp != null) {
            nextnode = temp.next;
            temp.next = prevnode;
            prevnode = temp;
            temp = nextnode;
        }
        first = prevnode;
    }

    void concat_list(basic_list l1) {
        node temp = l1.first;
        while (temp != null) {
            NEW = new node(temp.data);
            if (first == null) {
                first = NEW;
            } else {
                last.next = NEW;
            }
            last = NEW;
            temp = temp.next;
        }
        if (last != null) {
            last.next = null;
        }
    }

    int search() {
        System.out.print("enter number to be searched");
        int a = ob.nextInt();
        node temp = first;
        while (temp != null) {
            if (temp.data == a) {
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }

    void swap() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        System.out.print("enter first number to be swapped");
        int a = ob.nextInt();
        System.out.print("enter second number to be swapped");
        int b = ob.nextInt();
        if (a == b) {
            System.out.println("both numbers are same");
            return;
        }
        node temp1 = null, temp2 = null;
        node temp = first;
        while (temp != null) {
            if (temp.data == a) {
                temp1 = temp;
            }
            if (temp.data == b) {
                temp2 = temp;
            }
            temp = temp.next;
        }
        if (temp1 == null || temp2 == null) {
            System.out.println("element not found");
            return;
        }
        int tempdata = temp1.data;
        temp1.data = temp2.data;
        temp2.data = tempdata;
    }

    void del_beg() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        first = first.next;
    }

    void del_end() {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        if (first.next == null) {
            first = null;
            return;
        }
        node temp = first;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    void del_des(int k) {
        if (first == null) {
            System.out.print("the list is empty");
            return;
        }
        if (k == 1) {
            first = first.next;
            return;
        }
        int count = 1;
        node temp = first;
        node prevnode = null;
        while (temp != null) {
            if (count == k) {
                prevnode.next = temp.next;
                return;
            }
            prevnode = temp;
            temp = temp.next;
            count++;
        }
    }

    void ins_beg() {
        System.out.print("enter value to put at begening");
        int a = ob.nextInt();
        node temp = new node(a);
        temp.next = first;
        first = temp;
        if (last == null) {
            last = temp;
        }
    }

    void ins_end() {
        int a;
        System.out.print("enter value to enter at end");
        a = ob.nextInt();
        if (first == null) {
            node newnode = new node(a);
            first = newnode;
            last = newnode;
            return;
        }
        node temp = first;
        while (temp.next != null) {
            temp = temp.next;
        }
        node newnode = new node(a);
        temp.next = newnode;
        newnode.next = null;
    }

    void ins_des() {
        int i;
        System.out.print("enter value to insert at desired position");
        int a;
        a = ob.nextInt();
        node newnode = new node(a);
        if (first == null) {
            first = newnode;
            last = newnode;
            return;
        }
        node temp = first;
        int b;
        System.out.print("enter the desired position");
        b = ob.nextInt();
        for (i = 0; i < b - 1; i++) {
            if (temp.next == null) {
                break;
            }
            temp = temp.next;
        }
        newnode.next = temp.next;
        temp.next = newnode;
    }

    int binarySearch(int key) {
        int[] arr = listToArray();
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    void binarySearch() {
        System.out.print("enter number to search using binary search: ");
        int key = ob.nextInt();
        int result = binarySearch(key);
        if (result != -1) {
            System.out.println("element found at index: " + result);
        } else {
            System.out.println("element not found");
        }
    }

    int[] listToArray() {
        int size = 0;
        node temp = first;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        int[] arr = new int[size];
        temp = first;
        int i = 0;
        while (temp != null) {
            arr[i] = temp.data;
            temp = temp.next;
            i++;
        }
        return arr;
    }

    public static void main(String[] args) {
        basic_list l1 = new basic_list();
        Scanner ob = new Scanner(System.in);
        int choice = 1;
        while (choice != 0) {
            System.out.println("\n1. Create List");
            System.out.println("2. Display List");
            System.out.println("3. Sum");
            System.out.println("4. Largest/Smallest");
            System.out.println("5. Count Even/Odd");
            System.out.println("6. Add Even/Odd");
            System.out.println("7. Reverse");
            System.out.println("8. Search");
            System.out.println("9. Swap");
            System.out.println("10. Delete Beginning");
            System.out.println("11. Delete End");
            System.out.println("12. Delete Desired");
            System.out.println("13. Insert Beginning");
            System.out.println("14. Insert End");
            System.out.println("15. Insert Desired");
            System.out.println("16. Binary Search");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = ob.nextInt();
            switch (choice) {
                case 1: l1.createlist(); break;
                case 2: l1.disp(); break;
                case 3: System.out.println("Sum: " + l1.sum()); break;
                case 4: l1.largest_smallest(); break;
                case 5: l1.count_even_odd(); break;
                case 6: l1.add_even_odd(); break;
                case 7: l1.reverse(); break;
                case 8: if (l1.search() == 1) System.out.println("Element found"); else System.out.println("Element not found"); break;
                case 9: l1.swap(); break;
                case 10: l1.del_beg(); break;
                case 11: l1.del_end(); break;
                case 12: System.out.print("Enter position: "); l1.del_des(ob.nextInt()); break;
                case 13: l1.ins_beg(); break;
                case 14: l1.ins_end(); break;
                case 15: l1.ins_des(); break;
                case 16: l1.binarySearch(); break;
                case 0: break;
                default: System.out.println("Invalid choice");
            }
        }
    }
}
