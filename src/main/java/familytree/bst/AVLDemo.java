package bst;

/**
 * Demo πρόγραμμα για AVL Tree.
 *
 * Δείχνει:
 * - LL, RR, LR, RL περιστροφές
 * - inorder διάσχιση (ταξινομημένη)
 * - λειτουργία changeKey
 */
public class AVLDemo {

    public static void main(String[] args) {

        AVLTree avl = new AVLTree();

        System.out.println("=== DEMO AVL TREE ===\n");

        /* ===================== LL Περίπτωση ===================== */
        System.out.println("LL Περίπτωση (30, 20, 10):");
        avl.insert(30);
        avl.insert(20);
        avl.insert(10);
        avl.inorder();
        System.out.println();

        avl = new AVLTree(); // reset

        /* ===================== RR Περίπτωση ===================== */
        System.out.println("RR Περίπτωση (10, 20, 30):");
        avl.insert(10);
        avl.insert(20);
        avl.insert(30);
        avl.inorder();
        System.out.println();

        avl = new AVLTree(); // reset

        /* ===================== LR Περίπτωση ===================== */
        System.out.println("LR Περίπτωση (30, 10, 20):");
        avl.insert(30);
        avl.insert(10);
        avl.insert(20);
        avl.inorder();
        System.out.println();

        avl = new AVLTree(); // reset

        /* ===================== RL Περίπτωση ===================== */
        System.out.println("RL Περίπτωση (10, 30, 20):");
        avl.insert(10);
        avl.insert(30);
        avl.insert(20);
        avl.inorder();
        System.out.println();

        /* ===================== changeKey Demo ===================== */
        System.out.println("changeKey Demo:");
        avl.insert(40);
        avl.insert(50);
        avl.insert(60);

        System.out.print("Πριν το changeKey: ");
        avl.inorder();

        avl.changeKey(50, 25);

        System.out.print("Μετά το changeKey (50 → 25): ");
        avl.inorder();
    }
}
