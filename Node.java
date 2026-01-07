package application;

public class Node <T extends Comparable<T>> implements Comparable<Node<T>> {
	T data;
	Node<T> next;
	
	
	Node(T data){
		this.data =data;
		this.next=null;
	}
	


	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	

	@Override
	public String toString() {
		return "Node [data=" + data + ", next=" + next + "]";
	}



	@Override
	public int compareTo(Node<T> o) {
		// TODO Auto-generated method stub
		return this.data.compareTo(o.data);
	}    

	
}

