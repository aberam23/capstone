// linked list class for the electrons that hit the detector, in the order they arrived
public class LinkedList {

    public Node head;
    public Node tail;
    public int size;

    LinkedList(){
        head = null;
        tail = null;
        size = 0;
    }

    // singly linked lists, but keeps track of tail.
    // add electron at the end of the list (newest hit)
    public void add_at_tail(Electron data) {
        Node n = new Node(data);
        if (head == null) {
            head = n;
            tail = head;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    // average landing position y, found by walking the list
    public double get_mean_y() {
        if (size == 0) {
            return 0;
        }
        double sum = 0;
        Node curr = head;
        while (curr != null) {
            sum += curr.data.get_y();
            curr = curr.next;
        }
        return sum / size;
    }

    // how spread out the landing positions are
    public double get_standard_deviation_y() {
        if (size == 0) {
            return 0;
        }
        double mean = get_mean_y();
        double sum = 0;
        Node curr = head;
        while (curr != null) {
            double diff = curr.data.get_y() - mean;
            sum += diff * diff;
            curr = curr.next;
        }
        return Math.sqrt(sum / size);
    }

    // check to make sure the linked list is implemented correctly by iterating forwards,
    // verifying that the counted size matches size and that the last node reached is tail.
    public void sanity_check() {
        // count nodes, counting forward, remembering the last node
        Node curr = head;
        Node last = null;
        int count = 0;
        while (curr != null) {
            last = curr;
            curr = curr.next;
            count++;
        }

        // check that the count matches size, and tail really is the last node
        if (count == size && last == tail) {
            System.out.println("Basic sanity Checks passed");
        }
        else {
            // there was an error, here are the stats
            System.out.println("Count forward:  " + count);
            System.out.println("Size of LL:     " + size);
            System.out.println("Tail is last:   " + (last == tail));
            System.out.println("Sanity checks failed");
            System.exit(-1);
        }
    }

    // prints the first few electrons, sanity check
    public void print(int how_many) {
        Node curr = head;
        int i = 1;
        while (curr != null && i <= how_many) {
            curr.data.print_electron();
            if (curr.next != null && i < how_many)
                System.out.print(" -->  ");
            else if (curr.next != null)
                System.out.println(" --> ... (" + (size - how_many) + " more)");
            else
                System.out.println(" X");

            if (i % 4 == 0 && i < how_many) System.out.println();
            i = i + 1;
            curr = curr.next;
        }
        System.out.println();
    }
}
