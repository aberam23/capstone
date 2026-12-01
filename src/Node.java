// Node class for singly Linked List of Electrons
public class Node {

    public Electron data;
    public Node next;

    public Node(){
        this.data = new Electron();
        next = null;
    }

    public Node(Electron data){
        this.data = data;
        next = null;
    }
}
