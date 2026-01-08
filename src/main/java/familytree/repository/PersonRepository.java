package familytree.repository;

import familytree.model.Person;
import java.util.HashMap;
import java.util.Map;

/**
 * Repository που αποθηκεύει όλα τα άτομα
 * και υλοποιεί συγγενικές σχέσεις.
 */
public class PersonRepository {

    private Map<Integer, Person> persons = new HashMap<>();

    /* ===================== ΒΑΣΙΚΕΣ ΜΕΘΟΔΟΙ ===================== */

    public void addPerson(Person person) {
        persons.put(person.getId(), person);
    }

    public Person getPerson(int id) {
        return persons.get(id);
    }

    /* ===================== D.1 — ΠΑΤΕΡΑΣ / ΜΗΤΕΡΑ ===================== */

    public boolean isFather(int personId, int childId) {
        Person child = persons.get(childId);
        if (child == null) return false;

        return child.getFatherId() != null &&
               child.getFatherId() == personId;
    }

    public boolean isMother(int personId, int childId) {
        Person child = persons.get(childId);
        if (child == null) return false;

        return child.getMotherId() != null &&
               child.getMotherId() == personId;
    }

    /* ===================== D.2 — ΠΑΙΔΙ / ΑΔΕΛΦΙΑ ===================== */

    public boolean isChild(int childId, int parentId) {
        Person child = persons.get(childId);
        if (child == null) return false;

        return (child.getFatherId() != null && child.getFatherId() == parentId) ||
               (child.getMotherId() != null && child.getMotherId() == parentId);
    }

    public boolean isSibling(int idA, int idB) {
        if (idA == idB) return false;

        Person a = persons.get(idA);
        Person b = persons.get(idB);
        if (a == null || b == null) return false;

        boolean sameFather =
                a.getFatherId() != null &&
                a.getFatherId().equals(b.getFatherId());

        boolean sameMother =
                a.getMotherId() != null &&
                a.getMotherId().equals(b.getMotherId());

        return sameFather || sameMother;
    }

    /* ===================== ΜΕΡΟΣ Ε — ΕΤΕΡΟΘΑΛΗ ΑΔΕΛΦΙΑ ===================== */

    /**
     * Δύο άτομα είναι ετεροθαλή αδέλφια αν έχουν
     * ακριβώς έναν κοινό γονέα.
     */
    public boolean isHalfSibling(int idA, int idB) {

        if (idA == idB) return false;

        Person a = persons.get(idA);
        Person b = persons.get(idB);
        if (a == null || b == null) return false;

        boolean sameFather =
                a.getFatherId() != null &&
                a.getFatherId().equals(b.getFatherId());

        boolean sameMother =
                a.getMotherId() != null &&
                a.getMotherId().equals(b.getMotherId());

        // Ακριβώς ένας κοινός γονέας
        return sameFather ^ sameMother;
    }

    /* ===================== ΜΕΡΟΣ Ε — ΣΥΖΥΓΟΙ ===================== */

    /**
     * Έλεγχος αν δύο άτομα είναι σύζυγοι.
     * Υποθέτουμε αμοιβαία αναφορά spouseId.
     */
    public boolean isSpouse(int idA, int idB) {
        Person a = persons.get(idA);
        Person b = persons.get(idB);

        if (a == null || b == null) return false;
        if (a.getSpouseId() == null || b.getSpouseId() == null) return false;

        return a.getSpouseId() == idB && b.getSpouseId() == idA;
    }

    /* ===================== D.3 — ΠΑΠΠΟΥΣ / ΓΙΑΓΙΑ ===================== */

    public boolean isGrandparent(int grandparentId, int grandchildId) {
        Person grandchild = persons.get(grandchildId);
        if (grandchild == null) return false;

        Integer fatherId = grandchild.getFatherId();
        Integer motherId = grandchild.getMotherId();

        if (fatherId != null && isChild(fatherId, grandparentId)) return true;
        if (motherId != null && isChild(motherId, grandparentId)) return true;

        return false;
    }

    public boolean isGrandchild(int grandchildId, int grandparentId) {
        return isGrandparent(grandparentId, grandchildId);
    }

    /* ===================== D.4 — ΠΡΩΤΑ ΞΑΔΕΡΦΙΑ ===================== */

    public boolean isFirstCousin(int idA, int idB) {

        if (idA == idB) return false;

        Person a = persons.get(idA);
        Person b = persons.get(idB);
        if (a == null || b == null) return false;

        Integer aF = a.getFatherId();
        Integer aM = a.getMotherId();
        Integer bF = b.getFatherId();
        Integer bM = b.getMotherId();

        return (aF != null && bF != null && isSibling(aF, bF)) ||
               (aF != null && bM != null && isSibling(aF, bM)) ||
               (aM != null && bF != null && isSibling(aM, bF)) ||
               (aM != null && bM != null && isSibling(aM, bM));
    }
}
