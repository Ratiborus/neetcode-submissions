class BrowserHistory {

    private Node head;
    private Node cur;

    public BrowserHistory(String homepage) {
        head = new Node(homepage);
        cur = head; 
    }
    
    public void visit(String url) {
        cur.next = new Node(url);
        cur.next.prev  = cur;
        cur = cur.next;
    }
    
    public String back(int steps) {
        while(steps > 0 && cur != head) {
            cur = cur.prev;
            steps--;
        }
        return cur.url;
    }
    
    public String forward(int steps) {
        while (steps > 0 && cur.next != null) {
            cur = cur.next;
            steps--;
        }
        return cur.url;
    }

    public static class Node {
        public String url;
        public Node next;
        public Node prev;

        public Node(String url) {
            this.url = url;
        }
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */