public class AVLBSTNode<K, T> {
    public K key;
    public T data;
    public AVLBSTNode<K, T> left, right;
    public int height;

    public int getBalance() {
        int lh, rh;
        if (left == null) {
            lh = 0;
        } else {
            lh = left.getBalance();
        }

        if(right == null) {
            rh = 0;
        } else {
            rh = right.getBalance();
        }

        return rh - lh;
    }

    public void incHeight() {
        this.height++;
    }

    public void decHeight() {
        this.height--;
    }

    public AVLBSTNode(K key, T data) {

        this(key, data, null, null);
    }

    public AVLBSTNode(K key, T data, AVLBSTNode<K, T> left, AVLBSTNode<K, T> right) {
        this.key = key;
        this.data = data;
        this.left = left;
        this.right = right;
        this.height = 1;
    }

}