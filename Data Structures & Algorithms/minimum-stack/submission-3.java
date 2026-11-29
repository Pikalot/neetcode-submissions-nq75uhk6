class MinStack {
    Stack<int[]> stack;

    public MinStack() {
        this.stack = new Stack<>();
    }
    
    public void push(int value) {
        if (stack.isEmpty()) stack.push(new int[] {value, value});
        else {
            int[] pair = this.stack.peek();
            int min = Math.min(value, pair[1]);

            stack.push(new int[] {value, min});
        }
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek()[0];
    }
    
    public int getMin() {
        return stack.peek()[1];
    }
}

/** 
stack   4   -4       
min     4   -4  
out     p   p   p   p   -5  x   -1  x   -1  x   -1 p    p   p -4    x -4
*/


/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */