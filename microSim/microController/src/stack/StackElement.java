package stack;

public class StackElement {
	
	int element;
	StackElement next;
	
	public StackElement(int content, StackElement next) {
		element = content;
		this.next = next;
	}
	
}
