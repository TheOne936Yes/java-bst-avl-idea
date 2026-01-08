package bst;

/**
 * Κόμβος Δυαδικού Δέντρου Αναζήτησης (BST / AVL).
 */
public class Node {

    int key;
    int count;
    int height;     // ← ΑΥΤΟ ΠΡΕΠΕΙ ΝΑ ΥΠΑΡΧΕΙ
    Node left;
    Node right;

    public Node(int key) {
        this.key = key;
        this.count = 1;
        this.height = 1; // ← ΚΑΙ ΑΥΤΟ
        this.left = null;
        this.right = null;
    }
}
