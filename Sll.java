package application;

public class Sll <T extends Comparable<T>> {
	Node<T> first;
	Node<T> last;
	int size;
	
	
	public Node<T> getFirst() {
		return first;
	}
	
	public Node<T> getLast() {
		return last;
	}
	
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	
	public boolean isEmpty() {
		return first ==null;
		
	}
	
	public void Clear() {
		first = last=null;
		
	}
	
	
	
	public void print() {
		Node<T> pointer = first;
		while(pointer != null){
			System.out.println(pointer.toString());
			pointer = pointer.next;
		
		}
		
		
	}
	
	public void addFist(T data) {
		Node<T> n = new Node<T>(data);
		if(size == 0){
			first=last=n;
		}else{
			n.next = first;
			first = n;
		}
		size++;
		 
		
	}
	
	public void addLast(T data) {
		Node<T> n = new Node<T>(data);
		if(size == 0){
			first=last=n;
		}else{
			last.next = n;
			last = n;
		}
		size++;
		 
		
	}
	
	public void add(T data, int index) {
		if(index <0 || index > size)
			throw new IllegalArgumentException("Postion not vaild");
		Node<T> n = new Node<T>(data);
		Node<T> temp = first;
		for (int i = 1; i < index; i++) {
			temp=temp.next;
			n.next=temp.next;
			size++;
			
		}
		
		
	}
	
	public boolean removefirst() {
		if(isEmpty()) 
			return false;
		else if(size ==1)
			first =last =null;
		else {
			Node<T> temp = first;
			first = first.next;
			temp.next =null;
		}
		size --;
		return true;
	}
	
	public boolean removelast() {
		if(isEmpty()) 
			return false;
		else if(size ==1)
			first =last =null;
		else {
			Node<T> ptr = first;
			while(ptr.next != last) {
				ptr =ptr.next;
				ptr.next =null;
				last =ptr;
				size --;
			}
		}
			
		
		return true;
	}
	
	public boolean remove(int index) {
		if(index <0 || index > size-1)
			return false;
		if(index ==0)
			return removefirst();
		else if(index == size-1)
		return removelast();
		else {
		Node<T> curr = first;
		for (int i = 1; i < index; i++) {
			curr=curr.next;
			curr.next=curr.next.next;
			size--;
			
		}
		return true;
		}
	}
	
	public final boolean remove(T data) {
		if(isEmpty() || first == null)
			return false;
		else if(first.getData().compareTo(data)==0)
			return removefirst();
		else if(last.getData().compareTo(data)==0)
			return removelast();
		else {
			Node<T> curr = first.next;
			Node<T> ptr =first;
			while(curr != last && curr.getData().compareTo(data)!=0) {
				ptr =curr;
				curr = curr.next;
			}
			if(curr.getData().compareTo(data)==0) {
				ptr.next=curr.next;
			curr.next=null;
			size--;
			return true;
		}
			}
		return false;
		
	}
	
	public void printRevese(Node<T> node) {
		if(node != null) {
			printRevese(node.next);
			System.out.println(node.getData()+"->");
		}
		
	}
	
	public T find(int index) {
		if(isEmpty() || index < 0)
			throw new IllegalArgumentException("Postion not vaild");

        Node<T> curr = first;
        int currIndex = 0;

        while (curr != null) {
            if (currIndex == index) {
                return curr.data;  
            }
            curr = curr.next;
            currIndex++;
        }

        throw new IndexOutOfBoundsException("Index out of bounds"); 
    }
	
	
	 public T find(T value) {
	        Node<T> current = first;
	        while (current != null) {
	            if (current.data.equals(value)) {
	                return current.data;  
	            }
	            current = current.next;
	        }

	        return null;  
	    }
	
	
	
}
