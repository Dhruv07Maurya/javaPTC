
public class LL
{
	Node head;
	Node tail;
	int size;
	public LL() {
		size=0;
	}
	public void insert(int value) {
		if(size==0) {
			Node n=new Node(value);
			head=n;
			tail=n;
		} else {
			Node n=new Node(value);
			tail.next=n;
			tail=n;
		}
		size++;

	}
	public int deleteHead() {
		int d=head.value;
		head=head.next;
		size--;
		return d;
	}
	public int deleteLast() {
		Node temp;
		temp=head;
		int d=tail.value;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		tail=temp;
		temp.next=null;
		size--;
		return d;
	}

	public void size() {
		System.out.println("Size is: "+size);
	}
	public int deleteAt(int idx) {
		if(idx>=size || idx<0) return -1;
		Node temp=head;
		if(idx==0) return deleteHead();
		else if(idx==size-1) return deleteLast();

		for(int i=0; i<idx-1; i++) {
			temp=temp.next;
		}
		int d=temp.next.value;
		temp.next=temp.next.next;

		size--;
		return d;
	}
	
	
	public void insertAt(int idx,int val) {
	    if(idx<0 || idx>size)return;
	    Node n=new Node(val);
	    if(size==0){
	        head=tail=n;
	    }
        else if(idx==0){
            n.next=head;
            head=n;
        }else if(idx==size){
            tail.next=n;
            tail=tail.next;
        }else{
            Node temp=head;
            for(int i=0;i<idx-1;i++) temp=temp.next;
            n.next=temp.next;
            temp.next=n;
        }
        size++;
	}
	
	
	public void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.value+" -> ");
			temp=temp.next;
		}
		System.out.print("null");
		System.out.println();
	}

	public class Node {
		int value;
		Node next;

		public Node(int value) {
			this.value=value;
		}
	}

	public static void main (String[] args) {
		LL list=new LL();
		list.insert(3);
		list.insert(5);
		list.insert(7);
		
		
		list.display();
		list.insertAt(0,2);
		
		list.display();
		list.insertAt(2,4);

		
		list.display();
		list.size();
		list.insertAt(4,6);
		list.display();
	}

}
