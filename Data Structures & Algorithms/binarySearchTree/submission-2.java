class TreeMap {
    TreeNode head;

    public TreeMap() {}

    public void insert(int key, int val) {
        if (head == null) {
            head = new TreeNode(key, val);
            return;
        }
        TreeNode exists = getNode(key);
        if (exists != null) {
            exists.val = val;
        } else {
            TreeNode tmp = head;
            while ((key < tmp.key && tmp.left != null) || (key > tmp.key && tmp.right != null)) {
                if (key < tmp.key) {
                    tmp = tmp.left;
                } else {
                    tmp = tmp.right;
                }
            }
            TreeNode node = new TreeNode(key, val);
            if (key < tmp.key) {
                tmp.left = node;
            } else {
                tmp.right = node;
            }
        }
    }

    private TreeNode getNode(int key) {
        TreeNode tmp = head;
        while (tmp != null) {
            if (key < tmp.key) {
                tmp = tmp.left;
            } else if (key > tmp.key) {
                tmp = tmp.right;
            } else {
                return tmp;
            }
        }
        return tmp;
    }

    public int get(int key) {
        TreeNode tmp = getNode(key);
        return tmp == null ? -1 : tmp.val;
    }

    public int getMin() {
        if (head == null) {
            return -1;
        }
        TreeNode tmp = head;
        while (tmp.left != null) {
            tmp = tmp.left;
        }
        return tmp.val;
    }

    public int getMax() {
        if (head == null) {
            return -1;
        }
        TreeNode tmp = head;
        while (tmp.right != null) {
            tmp = tmp.right;
        }
        return tmp.val;
    }

    public void remove(int key) {
        if (head == null) {
            return;
        }
        TreeNode exists = getNode(key);
        if (exists == null) {
            return;
        }
        TreeNode par = null;
        TreeNode cur = head;
        while (cur != null && cur.key != key) {
            par = cur;
            if (key < cur.key) {
                cur = cur.left;
            } else if (key > cur.key) {
                cur = cur.right;
            }
        }
        if (cur.left == null || cur.right == null) {
            TreeNode child = cur.left == null ? cur.right : cur.left;
            if (par == null) {
                head = child;
                return;
            }
            if (par.left == cur) {
                par.left = child;
            } else {
                par.right = child;
            }
        } else {
            TreeNode right = cur.right;
            TreeNode toDelete = cur;
            cur = cur.right;
            TreeNode rightP = null;
            while(cur.left != null) {
                rightP = cur;
                cur = cur.left;
            }
            if (rightP != null) {
                rightP.left = cur.right;
                cur.right = toDelete.right;
            }
            cur.left = toDelete.left;
            if (par == null) {
                head = cur;
                return;
            }
            
            if (par.left == toDelete) {
                par.left = cur;
            } else {
                par.right = cur;
            }
        }
    }

    public List<Integer> getInorderKeys() {
        List<Integer> list = new ArrayList<>();
        Stack<TreeNode> s = new Stack<>();
        TreeNode cur = head;
        while(cur != null || !s.isEmpty()) {
            while (cur != null) {
                s.push(cur);
                cur = cur.left;
            }
            TreeNode n = s.pop();
            list.add(n.key);
            cur = n.right;
        }
        return list;
    }

    public static class TreeNode {
        public int key;
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode() {}
        public TreeNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
}
