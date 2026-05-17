class Node{
public int data;
public Node next;

public Node(int data)
{
this.data = data;
this.next =  null;
}

}

class List{
Node head = null;
Node tail = null;

//--------------insert at Head--------------------
public void insertAtHead(int data)
{
Node newNode = new Node(data);
if(head == null)
{
head = tail = newNode;
return;
}
newNode.next = head;
head = newNode;
}
//-----------insert at tail ---------------
public void insertAtTail(int data)
{
    Node newNode = new Node(data);
if(head == null)
{
head = tail =  newNode;
return ;
}

tail.next = newNode;
tail = newNode;
}

//print method
public void print()
{
if(head == null)
{
System.out.println("list is empty");
}
Node temp = head;
while(temp != null)
{
System.out.print(temp.data+" ");
temp = temp.next;
}
System.out.println();

}

// ------------Insert At Random Positon -----------------------
public void insertAtPosition(int position,int data)
{
    if(position <= 0)
    {
        System.out.println("Invalid position");
        return;
    }
    if(position == 1)
    {
        insertAtHead(data);
        return;
    }
    Node newNode = new Node(data);
    Node temp = head;
    int i = 1;

    while(i < position -1 && temp != null)
    {
        temp = temp.next;
        i++;
    }
    if(temp == null)
    {
        System.out.println("Position out of bound");
        return;
    }
    newNode.next = temp.next;
    temp.next = newNode;

    if(newNode.next == null)
    {
        tail = newNode;
    }
}
//----------------- Delete head -------------------

public void deleteHead()
{
    if(head == null)
    {
        System.out.println("List is already empty");
        return;
    }
    head = head.next;

    if(head == null)
    {
        tail = null;
    }
}
//--------------- Delete tail ----------------------
public void deleteTail()
{
    if(head == null)
    {
        System.out.println("List is already Empty");
        return;
    }
    //1,2
    Node temp = head;
    //if only one element
    if(temp.next == null )
    {
        head = tail =null;
        return;
        
    }

    while(temp.next.next != null)
    {
        temp = temp.next;
    }
    temp.next = null;
    tail = temp;
}

public void deleteAtPosition(int position)
{
    if(position <= 0)
    {
        System.out.println("Invalid index");
        return;
    }
    if(head == null)
    {
        System.out.println("List is already empty");
        return;
    }
    if(position == 1)
    {
        deleteHead();
        return;
    }
    Node temp = head;

    int i = 1;
    //1,2,3,4,5
    while( i < position -1 && temp != null)
    {
        i++;
        temp = temp.next;
    }
    if(temp == null || temp.next == null)
    {
        System.out.println("Index out of bounds");
        return;
    }
    temp.next = temp.next.next;
    if(temp.next == null)
    {
        tail = temp;
    }
       
}

public int sizeOfList()
{
    if(head == null)
    {
        return 0;
    }
    int count = 0;
    Node temp = head;
    //1,2,3,4,5
    while(temp != null)
    {
        temp = temp.next;
        count++;
    }
    return count;
}

}

public class Index
{
    public static void main(String []args)
    {
List l1 =  new List();
l1.insertAtHead(10);
l1.insertAtHead(20);
l1.insertAtHead(30);
l1.insertAtHead(40);
l1.insertAtTail(5);
l1.insertAtPosition(5, 500);
l1.insertAtPosition(6, 1000);
l1.insertAtPosition(7, 1000);
l1.print();
l1.deleteHead();
l1.print();
l1.deleteTail();
l1.print();
l1.deleteAtPosition(4);
l1.print();
l1.print();
System.out.println("Size of List : "+l1.sizeOfList());
l1.deleteHead();
l1.deleteTail();
l1.deleteTail();
System.out.println("Size of List : "+l1.sizeOfList());



    }

}