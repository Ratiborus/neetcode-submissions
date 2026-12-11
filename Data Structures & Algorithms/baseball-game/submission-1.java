class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> d = new ArrayDeque<>();
        for (String s : operations) {
            switch(s) {
                case "+":
                    int tmp = d.remove();
                    int last = tmp + d.peek();
                    d.push(tmp);
                    d.push(last);
                break;
                case "D": 
                    d.push(d.peek() * 2);
                break;
                case "C":
                    d.remove();
                break;
                default:
                    d.push(Integer.parseInt(s));
            }
        }
        int sum = 0;
        while(!d.isEmpty()) {
            sum += d.remove();
        }
        return sum;
    }
}