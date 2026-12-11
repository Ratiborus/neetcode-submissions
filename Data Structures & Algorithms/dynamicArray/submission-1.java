class DynamicArray {

    private int[] arr;
    private int size;

    public DynamicArray(int capacity) {
        arr = new int[capacity > 0 ? capacity : 0];
    }

    public int get(int i) {
        if (i >= 0 && i < size) {
            return arr[i];
        }
        return -1;
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (arr.length == size) {
            resize();
        }
        arr[size++] = n;
    }

    public int popback() {
        return arr[--size];
    }

    private void resize() {
        int[] resized = new int[size * 2];
        for(int i = 0; i < arr.length; i++) {
            resized[i] = arr[i];
        }
        arr = resized;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return arr.length;
    }
}
