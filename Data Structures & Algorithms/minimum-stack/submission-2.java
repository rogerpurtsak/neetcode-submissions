class MinStack {

    Deque<Integer> minStack = new ArrayDeque();
    Deque<Integer> stackikas = new ArrayDeque();
    private int lowest;
    public MinStack() {
    }
    
    public void push(int val) {
        minStack.push(val);
        if (stackikas.isEmpty() || val <= lowest) {
            lowest = val;
            stackikas.push(lowest);
        }//-400-300-200-100
    } //null-400-300-200-100
    
    public void pop() {
        if (minStack.peek().equals(stackikas.peek())) {
            stackikas.pop();
            minStack.pop();
        } else {
            minStack.pop();
        }
        
    }
    
    public int top() {
        return minStack.peek();
    }
    
    public int getMin() {
        return stackikas.peek();
    }
}
