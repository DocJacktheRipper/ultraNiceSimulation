package stack;
import microController.Sim;

public class ArrayStack implements Sim {

	private int[] elements;
	private int pointer;
	final private int maxSize = 8;

	public ArrayStack() {
		elements = new int[maxSize];
		pointer = maxSize-1;
	}
	
	public void push(int s) 
	{
		pointer++;
		if (pointer >= maxSize) {
			pointer = 0;
			System.out.println("Warnung: \nErster Eintrag im Stack wird überschrieben");
		}
		elements[pointer] = s;	
	}

	public int pop() {
		int temp = elements[pointer];
		pointer--;
		if (pointer < 0) {
			pointer = maxSize-1;
		}
		return temp;
	}

	public int[] getArray() {
		return elements;
	}

	
}
