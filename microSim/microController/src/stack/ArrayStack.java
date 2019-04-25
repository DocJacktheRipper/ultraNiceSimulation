package stack;

public class ArrayStack {

	private int[] elements;
	private int pointer;
	final private int maxSize = 8;

	public ArrayStack() {
		elements = new int[maxSize];
		pointer = 0;
	}
	
	public void push(int s) {
		pointer++;
		if (pointer >= maxSize) {
			pointer = 0;
			System.out.println("Warnung: \nErster eintrag im Stack wird überschrieben");
		}
		elements[pointer] = s;
	}

	public int pop() {
		return elements[pointer--];
	}

}
