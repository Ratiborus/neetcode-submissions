// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        int s = 0;
        int e = pairs.size() - 1;
        sort(pairs, s, e);
        return pairs;
    }

    private void sort(List<Pair> arr, int s, int e) {
        if (e - s < 1) {
            return;
        } 
        int m = (s + e) / 2;
        sort(arr, s, m);
        sort(arr, m + 1, e);
        merge(arr, s, m, e);
    }

    private void merge(List<Pair> arr, int s, int m, int e) {
        int ls = m - s + 1;
        int rs = e - m;
        Pair[] la = new Pair[ls];
        Pair[] ra = new Pair[rs];

        for(int i = 0; i < ls; i++) {
            la[i] = arr.get(s + i);
        }
        for(int i = 0; i < rs; i++) {
            ra[i] = arr.get(m + i + 1);
        }

        int i = 0;
        int j = 0;
        int k = s;
        while(i < ls && j < rs) {
            arr.remove(k);
            if (ra[j].key < la[i].key) {
                arr.add(k++, ra[j++]);
            } else {
                arr.add(k++, la[i++]);
            }
        }

        while(i < ls) {
            arr.remove(k);
            arr.add(k++, la[i++]);
        }
        while(j < rs) {
            arr.remove(k);
            arr.add(k++, ra[j++]);
        }
    }
}
