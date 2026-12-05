public class AVLBST<K extends Comparable<K>, T> implements IBST<K, T> {
    private AVLBSTNode<K, T> root, current;
    private int count;

    public AVLBST() {
        root = current = null;
        count = 0;
    }

    public boolean empty() {
        return root == null;
    }

    public int size() {
        return count;
    }

    public boolean full() {
        return false;
    }

    public boolean findKey(K key) {
        AVLBSTNode<K, T> p = root, q = root;

        if (empty())
            return false;

        while (p != null) {
            q = p;
            int res = key.compareTo(p.key);
            if (res == 0) {
                current = p;
                return true;
            } else if (res < 0) {
                p = p.left;
            } else {
                p = p.right;
            }

        }

        current = q;
        return false;
    }

    public T retrieve() {
        if (empty()) {
            return null;
        }
        return current.data;
    }

    private int nodeHeight(AVLBSTNode<K, T> p) {
        if (p == null) {
            return 0;
        }

        return p.getHeight();
    }

    private void updateHeight(AVLBSTNode<K, T> p) {
        if (nodeHeight(p.left) > nodeHeight(p.right)) {
            p.setHeight(1 + nodeHeight(p.left));
        } else {
            p.setHeight(1 + nodeHeight(p.right));
        }
    }

    private AVLBSTNode<K, T> leftRotate(AVLBSTNode<K, T> n) {
        AVLBSTNode<K, T> tmp = n.right.left;

        n.right.left = n;
        n = n.right;
        n.left.right = tmp;

        updateHeight(n.left); // old root first
        updateHeight(n);

        return n;
    }

    private AVLBSTNode<K, T> rightRotate(AVLBSTNode<K, T> n) {
        AVLBSTNode<K, T> tmp = n.left.right;

        n.left.right = n;
        n = n.left;
        n.right.left = tmp;

        updateHeight(n.right);
        updateHeight(n);

        return n;
    }

    private AVLBSTNode<K, T> rebalance(AVLBSTNode<K, T> n) {
        updateHeight(n);

        if (n.getBalance() == 2) {
            if (n.right.getBalance() >= 0) {
                n = leftRotate(n);
            } else {
                n.right = rightRotate(n.right);
                n = leftRotate(n);
            }
        } else if (n.getBalance() == -2) {
            if (n.left.getBalance() <= 0) {
                n = rightRotate(n);
            } else {
                n.left = leftRotate(n.left);
                n = rightRotate(n);
            }
        }

        return n;
    }

    public boolean insert(K key, T data) {
        AVLBSTNode<K, T> q = current;

        if (findKey(key)) {
            current = q;
            return false;
        }
        root = insertHelper(root, key, data);
        count++;
        findKey(key);
        return true;
    }

    private AVLBSTNode<K, T> insertHelper(AVLBSTNode<K, T> n, K key, T data) {
        if (n == null) {
            return new AVLBSTNode<K, T>(key, data);
        }

        AVLBSTNode<K, T> tmp;

        if (n.key.compareTo(key) < 0) {
            tmp = insertHelper(n.right, key, data);
            n.right = tmp;

        } else {
            tmp = insertHelper(n.left, key, data);
            n.left = tmp;
        }

        return rebalance(n);

    }

    public boolean removeKey(K key) {
        AVLBSTNode<K, T> q = current;

        if (!findKey(key)) {
            current = q;
            return false;

        }

        root = removeHelper(root, key);
        current = root;

        count--;
        return true;
    }

    private AVLBSTNode<K, T> removeHelper(AVLBSTNode<K, T> n, K key) {
        if (n == null) {
            return null;
        }

        if (n.key.compareTo(key) < 0) {
            n.right = removeHelper(n.right, key);
        } else if (n.key.compareTo(key) > 0) {
            n.left = removeHelper(n.left, key);
        } else {
            if (n.left == null) {
                return n.right;
            } else if (n.right == null) {
                return n.left;
            } else {
                AVLBSTNode<K, T> min = n.right;

                // smallest node in right
                while (min.left != null) {
                    min = min.left;
                }

                n.key = min.key;
                n.data = min.data;

                n.right = removeHelper(n.right, n.key);
            }
            
        }

        return rebalance(n);

    }

    public LinkedList<T> inOrder() {
        LinkedList<T> list = new LinkedList<T>();
        inOrderHelper(root, list);
        return list;
    }

    private void inOrderHelper(AVLBSTNode<K, T> p, LinkedList<T> list) {
        if (p != null) {
            inOrderHelper(p.left, list);
            list.insert(p.data);
            inOrderHelper(p.right, list);
        }

    }

    public LinkedList<T> rangeSearch(K low, K high) {
        LinkedList<T> list = new LinkedList<T>();
        rangeSearchHelper(root, low, high, list);
        return list;
    }

    private void rangeSearchHelper(AVLBSTNode<K, T> p, K low, K high, LinkedList<T> list) {
        if (p == null) {
            return;
        }
        int resLow = low.compareTo(p.key);
        int resHigh = high.compareTo(p.key);
        if (resLow < 0) {
            rangeSearchHelper(p.left, low, high, list);
        }
        if (resLow <= 0 && resHigh >= 0) {
            list.insert(p.data);
        }
        if (resHigh > 0) {
            rangeSearchHelper(p.right, low, high, list);
        }
    }

    public int height() {
        return nodeHeight(root);
    }

    public int nbKeyComp(K key) {
        return nbKeyCompHelper(root, key);
    }

    private int nbKeyCompHelper(AVLBSTNode<K, T> p, K key) {
        if (p == null) {
            return 0;
        }
        int res = key.compareTo(p.key);
        if (res == 0) {
            return 1;
        } else if (res < 0) {
            return 1 + nbKeyCompHelper(p.left, key);
        } else {
            return 1 + nbKeyCompHelper(p.right, key);
        }
    }

}
