class MinStack {

    private Node dummy;
    private Node tail;
    private Node min;

    public MinStack() {
        dummy = new Node(0);
        tail = dummy;
    }
    
    public void push(int val) { //dummy -> 1(1) -> 2(1) -> 0(0)
        Node n = new Node(val);
        if (tail == dummy) {
            n.min = val;
        } else {
            n.min = val < tail.min ? val : tail.min;
        }
        tail.next = n;
        n.prev = tail;
        tail = n;
    }
    
    public void pop() {
        if (tail == dummy) {
            return;
        }
        tail = tail.prev;
        tail.next.prev = null;
        tail.next = null;
    }
    
    public int top() {
        return tail.val;
    }
    
    public int getMin() {
        return tail.min;
    }

    public static class Node {
        public int val;
        public Node next;
        public Node prev;
        public int min;

        public Node(int val) {
            this.val = val;
        }
    }
}
