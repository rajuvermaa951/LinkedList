class Node
{
    int data;
    Node next;
    Node prev;

    public Node(int data)
    {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

}

class List{
    Node head = null;
    Node tail = null;

    public void insertAtHead(int data)
    {
        Node newNode = new Node(data);
        if(head == null)
        {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    //---------------print list ----------------
    public void print()
    {
        if(head == null)
        {
        System.out.println("List is empty");
        return;
        }
        Node temp = head;

        while(temp != null)
        {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    //---------------insert at tail --------------------------
    public void insertAtTail(int data)
    {
        Node newNode = new Node(data);
        if(tail == null)
        {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev= tail;
        tail = newNode;
       

    }
    //------------insert at random position -----------------
    public void insertAtPosition(int position,int data)
    {
        if(position <= 0 )
        {
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1)
        {
            insertAtHead(data);
            return;
        }
        Node newNode = new Node(data);
        int i = 1;
        Node temp = head;
        //1,2,3,4,5,
        while(i < position-1 && temp != null)
        {
            temp = temp.next;
            i++;
        }
        if(temp == null)
        {
        System.out.println("Index out of bounds");
        return;
        }
        if(temp.next  == null)
        {
            insertAtTail(data);
            return;
        }
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }
    

    
}

public class DoublyLinkedList
{
    public static void main(String[] args) {
    List dll = new List();

    dll.insertAtHead(10);
    dll.print(); 
    dll.insertAtTail(100);
    dll.insertAtTail(100);
    dll.print();
    dll.insertAtPosition(2, 20);
    dll.print();
    dll.insertAtPosition(3, 50);
    dll.print();
    }

}