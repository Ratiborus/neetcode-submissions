class MyLinkedList {

    private Node dummy;
    private Node tail;
    private int size;

    public MyLinkedList() {
        dummy = new Node(0);
        tail = dummy;
    }
    
    public int get(int index) {// dummy -> 6 -> 1 -> 2 -> 0 -> 4 -> null
        if (index < 0 || index >= size) { //4 | size = 5
            return -1;
        }
        Node tmp = dummy.next;//6
        while(index > 0) {//0
            tmp = tmp.next;//4
            index--;
        }
        return tmp.val;
    }
    
    public void addAtHead(int val) { // dummy -> 6 -> 1 -> 2 -> 0 -> null
        Node tmp = dummy.next; // 2
        dummy.next = new Node(val); //1
        dummy.next.next = tmp; //dumy -> 1 -> 2 -> 7 -> null
        size++;//4
        if (size == 1) {
            tail = dummy.next; // 7
        }
    }
    
    public void addAtTail(int val) {// dummy -> 6 -> 1 -> 2 -> 0 -> 4 -> null
        tail.next = new Node(val);
        size++;//5
        tail = tail.next;
    }
    
    public void addAtIndex(int index, int val) { // dummy -> 1 -> 2 -> 7 -> 0 -> null | 3, 0
        if (index < 0 || index > size) {
            return;
        }
        Node node = dummy;
        int cnt = index;
        while(cnt > 0){//0
            node = node.next; //7
            cnt--;
        }
        Node tmp = node.next; //null
        node.next = new Node(val); // dummy -> 1 -> 2 -> 7 -> 0 -> null
        node.next.next = tmp;
        if (size == 1 || index == size) {
            tail = node.next;
        }
        size++; // 4
    }
    
    public void deleteAtIndex(int index) {// dummy -> 1 -> 2 -> 0 -> null
        if (index < 0 || index >= size) {
            return;
        }
        Node par = dummy;//dummy
        Node node = dummy.next;//1
        while(index > 0) {//0
            par = node;//2
            node = node.next;//7
            index--;
        }
        if (node != null) {
            par.next = node.next;
            node.next = null;
        } else {
            par.next = null;
        }
        if (node != null && tail == node) {
            tail = par;
        }
        size--;//3
    }

    public static class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */