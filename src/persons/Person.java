package persons;

/**
 * Αναπαράσταση ενός προσώπου από το persons.csv.
 * Κάθε αντικείμενο Person αντιστοιχεί σε μία γραμμή του αρχείου.
 */
public class Person {

    private String id;
    private String name;
    private String gender;
    private String fatherId;
    private String motherId;
    private String spouseId;

    /**
     * Constructor για το Person.
     *
     * @param id μοναδικό αναγνωριστικό
     * @param name πλήρες όνομα
     * @param gender φύλο (Male / Female / Unknown)
     * @param fatherId id πατέρα (null αν άγνωστο)
     * @param motherId id μητέρας (null αν άγνωστο)
     * @param spouseId id συζύγου (null αν δεν υπάρχει)
     */
    public Person(String id, String name, String gender,
                  String fatherId, String motherId, String spouseId) {

        this.id = id;
        this.name = name;
        this.gender = gender;
        this.fatherId = fatherId;
        this.motherId = motherId;
        this.spouseId = spouseId;
    }

    /* ================= GETTERS ================= */

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getFatherId() {
        return fatherId;
    }

    public String getMotherId() {
        return motherId;
    }

    public String getSpouseId() {
        return spouseId;
    }
}
