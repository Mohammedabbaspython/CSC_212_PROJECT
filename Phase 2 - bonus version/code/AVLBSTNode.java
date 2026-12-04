public class AVLBSTNode<K, T> {
    public K key;
    public T data;
    public AVLBSTNode<K, T> left, right;
    public int balance;

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public AVLBSTNode(K key, T data) {

        this(key, data, null, null);
    }

    public AVLBSTNode(K key, T data, AVLBSTNode<K, T> left, AVLBSTNode<K, T> right) {
        this.key = key;
        this.data = data;
        this.left = left;
        this.right = right;
        this.balance = 0;
    }

    
}