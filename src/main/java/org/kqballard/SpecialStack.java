package org.kqballard;

import java.util.EmptyStackException;
import java.util.Stack;

public class SpecialStack extends Stack<Integer> {

	private final int maxSize;
	private Stack<Integer> mins = new Stack<Integer>();
	
	public SpecialStack(int maxSize) {
		this.maxSize = maxSize;
	}

	@Override
	public Integer push(Integer item) {
		
		if (isFull()) {
			throw new StackOverflowError();
		}
		Integer min;
		if (!isEmpty()) {
			min = mins.peek();
		}
		else {
			min = Integer.MAX_VALUE;
		}
		
		if ((int)item < (int)min) {
			mins.push(item);
		}
		else {
			mins.push(min);
		}
		return super.push(item);
	}
	
	@Override
	public Integer pop() {
		
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		mins.pop();
		return super.pop();
	}
	
	@Override
	public boolean isEmpty() {
		return super.empty();
	}
	
	public boolean isFull() {
		return super.size() == maxSize;
	}
	
	public Integer getMin() {
		return mins.peek();
	}
}
