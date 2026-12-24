// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        List<List<Pair>> list = new ArrayList<>();
        if (pairs.isEmpty()) {
            return list;
        }
        list.add(copy(pairs));
        for(int i = 1; i < pairs.size(); i++) {
            int j = i - 1;
            while(j >= 0 && pairs.get(j).key > pairs.get(j + 1).key) {
                Pair tmp = pairs.remove(j);
                pairs.add(j + 1, tmp);
                j--;
            }
            list.add(copy(pairs));
        }
        return list;
    }

    private Pair copy(Pair p) {
        return new Pair(p.key, p.value);
    }

    private List<Pair> copy(List<Pair> l) {
        List<Pair> res = new ArrayList<>();
        for(Pair p : l) {
            res.add(p);
        }
        return res;
    }
}
