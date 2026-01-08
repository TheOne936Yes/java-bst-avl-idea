package persons;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests για τη φόρτωση και επεξεργασία του persons.csv.
 */
public class PersonRepositoryTest {

    private static PersonRepository repository;

    @BeforeAll
    static void setup() {
        repository = new PersonRepository();
        repository.loadFromCSV("persons.csv");
    }

    /**
     * Έλεγχος ότι φορτώθηκαν όλες οι εγγραφές του CSV.
     * (25 άτομα, χωρίς την κεφαλίδα)
     */
    @Test
    void testTotalNumberOfPersons() {
        assertEquals(25, repository.getAllPersons().size(),
                "Ο αριθμός των προσώπων δεν είναι σωστός");
    }

    /**
     * Έλεγχος ότι συγκεκριμένο id αντιστοιχεί στο σωστό όνομα.
     */
    @Test
    void testIdToNameMapping() {
        Person p = repository.getById("1");
        assertNotNull(p);
        assertEquals("Γεώργιος Παπαδόπουλος", p.getName());
    }

    /**
     * Έλεγχος ότι το name → id ευρετήριο λειτουργεί σωστά.
     */
    @Test
    void testNameToIdMapping() {
        String id = repository.getIdByName("Ελένη Παπαδοπούλου");
        assertEquals("2", id);
    }

    /**
     * Έλεγχος ότι τα κενά πεδία στο CSV αποθηκεύονται ως null.
     */
    @Test
    void testNullParentFields() {
        Person p = repository.getById("1");
        assertNull(p.getFatherId());
        assertNull(p.getMotherId());
    }
}
