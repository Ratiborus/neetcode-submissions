class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> d = new ArrayDeque<>();
        for (int s : students) {
            d.add(s);
        }
        //1,1,0,0
        //0,1,0,1
        int cnt = 0;
        int s = 0;
        while(!d.isEmpty()) {
            if (cnt > d.size()) {
                return d.size();
            }
            if (d.peek() == sandwiches[s]) {
                d.remove();
                s++;
                cnt = 0;
            } else {
                d.add(d.remove());
                cnt++;
            }
        }
        return d.size();
    }
}