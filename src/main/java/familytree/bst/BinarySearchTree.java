package bst;

/**
 * Υλοποίηση Δυαδικού Δέντρου Αναζήτησης (Binary Search Tree).
 *
 * Υποστηρίζει:
 * - εισαγωγή κλειδιών
 * - διαγραφή κλειδιών
 * - καταγραφή διπλότυπων μέσω count
 * - inorder, preorder και postorder διασχίσεις
 */
public class BinarySearchTree {

    protected Node root; // Ρίζα του δέντρου

    /**
     * Δημιουργεί ένα κενό BST.
     */
    public BinarySearchTree() {
        this.root = null;
    }

    /* ===================== INSERT ===================== */

    /**
     * Εισαγωγή κλειδιού στο BST.
     *
     * @param key το κλειδί προς εισαγωγή
     */
    public void insert(int key) {
        root = insertRec(root, key);
    }

    protected Node insertRec(Node current, int key) {
        if (current == null) {
            return new Node(key);
        }

        if (key < current.key) {
            current.left = insertRec(current.left, key);
        } else if (key > current.key) {
            current.right = insertRec(current.right, key);
        } else {
            // Διπλότυπο κλειδί
            current.count++;
        }

        return current;
    }

    /* ===================== DELETE ===================== */

    /**
     * Διαγραφή κλειδιού από το BST.
     *
     * Αν ο count > 1, μειώνεται μόνο ο count.
     *
     * @param key το κλειδί προς διαγραφή
     */
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    protected Node deleteRec(Node current, int key) {

        if (current == null) {
            return null;
        }

        if (key < current.key) {
            current.left = deleteRec(current.left, key);
        } else if (key > current.key) {
            current.right = deleteRec(current.right, key);
        } else {
            // Βρέθηκε το κλειδί

            if (current.count > 1) {
                current.count--;
                return current;
            }

            // Κόμβος με 0 ή 1 παιδί
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            // Κόμβος με 2 παιδιά
            Node successor = findMin(current.right);
            current.key = successor.key;
            current.count = successor.count;
            current.right = deleteRec(current.right, successor.key);
        }

        return current;
    }

    protected Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /* ===================== TRAVERSALS ===================== */

    /**
     * Inorder διάσχιση (αριστερά - ρίζα - δεξιά).
     */
    public void inorder() {
        System.out.print("Inorder: ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            for (int i = 0; i < node.count; i++) {
                System.out.print(node.key + " ");
            }
            inorderRec(node.right);
        }
    }

    /**
     * Preorder διάσχιση (ρίζα - αριστερά - δεξιά).
     */
    public void preorder() {
        System.out.print("Preorder: ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node != null) {
            for (int i = 0; i < node.count; i++) {
                System.out.print(node.key + " ");
            }
            preorderRec(node.left);
            preorderRec(node.right);
        }
    }

    /**
     * Postorder διάσχιση (αριστερά - δεξιά - ρίζα).
     */
    public void postorder() {
        System.out.print("Postorder: ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node != null) {
            postorderRec(node.left);
            postorderRec(node.right);
            for (int i = 0; i < node.count; i++) {
                System.out.print(node.key + " ");
            }
        }
    }
}
