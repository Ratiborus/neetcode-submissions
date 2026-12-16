class Deque {

    private Node head;
    private Node tail;
    private int size;

    public Deque() {
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void append(int val) {
       if (tail == null) {
        head = new Node(val);
        tail = head;
       } else {
        tail.next = new Node(val);
        tail.next.prev = tail;
        tail = tail.next;
       }
        size++;
    }

    public void appendleft(int value) {
        if (head == null) {
            head = new Node(value);
            tail = head;
        } else {
            head.prev = new Node(value);
            head.prev.next = head;
            head = head.prev;
        }
        size++;
    }

    public int pop() {
        if (size == 0) {
            return -1;
        }
        if (size == 1) {
            Node res = head;
            head = null;
            tail = null;
            size--;
            return res.val;
        } else {
            Node res = tail;
            tail = tail.prev;
            tail.next = null;
            size--;
            return res.val;            
        }
    }

    public int popleft() {
        if (size == 0) {
            return -1;
        }
        if (size == 1) {
            Node tmp = head;
            head = null;
            tail = null;
            size--;
            return tmp.val;
        } else {
            Node tmp = head;
            head = head.next;
            head.prev = null;
            size--;
            return tmp.val;
        }
    }

    public static class Node {
        private int val;
        private Node next;
        private Node prev;

        public Node(int val) {
            this.val = val;
        }
    }
}
