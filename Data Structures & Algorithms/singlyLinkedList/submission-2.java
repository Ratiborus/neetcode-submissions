class LinkedList {

    private Node dummy;
    private Node tail;

    public LinkedList() {
        dummy = new Node(0);
        tail = dummy;
    }

    public int get(int index) {
        if (tail == dummy) {
            return -1;
        }
        Node tmp = dummy.next;
        while (index > 0 && tmp != null && tmp.next != null) {
            tmp = tmp.next;
            index--;
        }
        return index == 0 ? tmp.val : -1;
    }

    public void insertHead(int val) { // dummy -> 0 -> 1 -> 2  tail = 2
        if (tail == dummy) {
            dummy.next = new Node(val);
            tail = dummy.next;
        } else {
            Node tmp = dummy.next;
            dummy.next = new Node(val);
            dummy.next.next = tmp;
        }
    }

    public void insertTail(int val) {
        tail.next = new Node(val);
        tail = tail.next;
    }

    public boolean remove(int index) {
        if (tail == dummy) {
            return false;
        }
        Node par = dummy; 
        Node toDelete = dummy.next;
        while(index > 0 && toDelete != null && toDelete.next != null) {
            par = toDelete; // 0
            toDelete = toDelete.next; // 1
            index--;
        }
        if (index != 0 || toDelete == null) {
            return false;
        }
        par.next = toDelete.next; // 2
        toDelete.next = null;
        if (toDelete == tail) {
            tail = par.next == null ? par : par.next;
        }
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();
        if (tail == dummy) {
            return list;
        }
        Node tmp = dummy.next;
        list.add(tmp.val);
        while(tmp.next != null) {
            tmp = tmp.next;
            list.add(tmp.val);
        }
        return list;
    }

    public static class Node {
        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }
    }
}
