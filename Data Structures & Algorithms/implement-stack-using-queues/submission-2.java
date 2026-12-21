class MyStack {

    Deque<Integer> one = new ArrayDeque<>();
    Deque<Integer> two = new ArrayDeque<>();

    public MyStack() {
        
    }
    
    public void push(int x) {
        if (one.isEmpty()) {
            two.add(x);
        } else {
            one.add(x);
        }
    }
    
    public int pop() {
        Deque<Integer> source = one.isEmpty() ? two : one;
        Deque<Integer> target = one.isEmpty() ? one : two;
        while(source.size() > 1) {
            target.add(source.remove());
        }
        return source.remove();
    }
    
    public int top() {
        Integer res = pop();
        if (one.isEmpty()) {
            two.add(res);
        } else {
            one.add(res);
        }
        return res;
    }
    
    public boolean empty() {
        return one.isEmpty() && two.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */