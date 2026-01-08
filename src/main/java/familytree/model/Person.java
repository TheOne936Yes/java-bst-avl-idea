package familytree.model;

/**
 * Κλάση που αναπαριστά ένα άτομο του οικογενειακού δέντρου.
 */
public class Person {

    private int id;
    private String name;
    private Integer fatherId;
    private Integer motherId;
    private Integer spouseId; // ← ΠΡΟΣΘΗΚΗ

    public Person(int id, String name,
                  Integer fatherId,
                  Integer motherId,
                  Integer spouseId) {

        this.id = id;
        this.name = name;
        this.fatherId = fatherId;
        this.motherId = motherId;
        this.spouseId = spouseId;
    }

    // ===== GETTERS =====

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getFatherId() {
        return fatherId;
    }

    public Integer getMotherId() {
        return motherId;
    }

    public Integer getSpouseId() {
        return spouseId;
    }
}
