package bst;

/**
 * Demo πρόγραμμα για το Binary Search Tree.
 *
 * Τα κλειδιά προέρχονται από τα 4 τελευταία ψηφία
 * των ΑΜ των μελών της ομάδας.
 *
 * Τα μέλη έχουν ταξινομηθεί αλφαβητικά με βάση το επώνυμο:
 * 1. Γρηγόρης (ΑΜ: 1245584 → 5584)
 * 2. Σαξίλης  (ΑΜ: 2875774 → 5774)
 *
 * Οι τιμές επαναλαμβάνονται κυκλικά ώστε να υπάρχουν
 * τουλάχιστον 6 εισαγωγές και να ελεγχθεί η διαχείριση διπλοτύπων.
 */
public class BSTDemo {

    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        int[] keys = {5584, 5774, 5584, 5774, 5584, 5774};

        System.out.println("Εισαγωγή κλειδιών στο BST (αλφαβητικά κατά επώνυμο):");
        for (int key : keys) {
            System.out.print(key + " ");
            bst.insert(key);
        }
        System.out.println("\n");

        System.out.println("Αποτελέσματα διασχίσεων:");
        bst.inorder();
        bst.preorder();
        bst.postorder();

        System.out.println("\nΣημείωση:");
        System.out.println("Η inorder διάσχιση εμφανίζει τα κλειδιά σε αύξουσα σειρά,");
        System.out.println("λαμβάνοντας υπόψη τον αριθμό εμφανίσεων (count) κάθε κλειδιού.");
    }
}
