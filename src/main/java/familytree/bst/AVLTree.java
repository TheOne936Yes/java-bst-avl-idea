package bst;

/**
 * AVL Tree – αυτοεξισορροπούμενο Δυαδικό Δέντρο Αναζήτησης.
 *
 * Υποστηρίζει:
 * - insert
 * - delete
 * - changeKey
 *
 * με αυτόματη εξισορρόπηση.
 */
public class AVLTree extends BinarySearchTree {

    /* ===================== INSERT ===================== */

    @Override
    public void insert(int key) {
        root = insertAVL(root, key);
    }

    private Node insertAVL(Node node, int key) {

        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insertAVL(node.left, key);
        } else if (key > node.key) {
            node.right = insertAVL(node.right, key);
        } else {
            node.count++;
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && key < node.left.key)
            return rotateRight(node);

        // RR
        if (balance < -1 && key > node.right.key)
            return rotateLeft(node);

        // LR
        if (balance > 1 && key > node.left.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RL
        if (balance < -1 && key < node.right.key) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    /* ===================== DELETE ===================== */

    @Override
    public void delete(int key) {
        root = deleteAVL(root, key);
    }

    private Node deleteAVL(Node node, int key) {

        if (node == null) {
            return null;
        }

        if (key < node.key) {
            node.left = deleteAVL(node.left, key);
        } else if (key > node.key) {
            node.right = deleteAVL(node.right, key);
        } else {

            // Περίπτωση διπλότυπου
            if (node.count > 1) {
                node.count--;
                return node;
            }

            // Κόμβος με 0 ή 1 παιδί
            if (node.left == null || node.right == null) {
                node = (node.left != null) ? node.left : node.right;
            } else {
                // Κόμβος με 2 παιδιά
                Node successor = minValueNode(node.right);
                node.key = successor.key;
                node.count = successor.count;
                successor.count = 1;
                node.right = deleteAVL(node.right, successor.key);
            }
        }

        if (node == null) {
            return null;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && getBalance(node.left) >= 0)
            return rotateRight(node);

        // LR
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RR
        if (balance < -1 && getBalance(node.right) <= 0)
            return rotateLeft(node);

        // RL
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    /* ===================== CHANGE KEY ===================== */

    /**
     * Αλλάζει ένα κλειδί παλιό → νέο.
     *
     * Υλοποίηση:
     * 1. Διαγραφή παλιού κλειδιού
     * 2. Εισαγωγή νέου κλειδιού
     *
     * @param oldKey παλιό κλειδί
     * @param newKey νέο κλειδί
     */
    public void changeKey(int oldKey, int newKey) {
        delete(oldKey);
        insert(newKey);
    }

    /* ===================== HELPERS ===================== */

    protected int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    protected int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    /* ===================== ROTATIONS ===================== */

    protected Node rotateRight(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    protected Node rotateLeft(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }
}
