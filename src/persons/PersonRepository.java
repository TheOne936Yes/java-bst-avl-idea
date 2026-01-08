package persons;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Κλάση υπεύθυνη για τη φόρτωση και αποθήκευση των δεδομένων
 * του αρχείου persons.csv στη μνήμη.
 */
public class PersonRepository {

    private Map<String, Person> personsById = new HashMap<>();
    private Map<String, String> idByName = new HashMap<>();

    /**
     * Φορτώνει το persons.csv από τον ριζικό φάκελο του project.
     */
    public void loadFromCSV(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {

                // Παράλειψη header
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] tokens = line.split(",", -1);

                if (tokens.length != 6) {
                    System.err.println("⚠️ Λάθος γραμμή CSV: " + line);
                    continue;
                }

                String id = tokens[0].trim();
                String name = tokens[1].trim();
                String gender = tokens[2].trim();

                String fatherId = tokens[3].trim().isEmpty() ? null : tokens[3].trim();
                String motherId = tokens[4].trim().isEmpty() ? null : tokens[4].trim();
                String spouseId = tokens[5].trim().isEmpty() ? null : tokens[5].trim();

                Person person = new Person(
                        id, name, gender,
                        fatherId, motherId, spouseId
                );

                personsById.put(id, person);
                idByName.put(name, id);
            }

        } catch (IOException e) {
            System.err.println("❌ Σφάλμα κατά την ανάγνωση του CSV: " + e.getMessage());
        }
    }

    /**
     * Επιστρέφει Person με βάση το id.
     */
    public Person getById(String id) {
        return personsById.get(id);
    }

    /**
     * Επιστρέφει id με βάση το όνομα.
     */
    public String getIdByName(String name) {
        return idByName.get(name);
    }

    /**
     * Επιστρέφει το σύνολο των προσώπων.
     */
    public Map<String, Person> getAllPersons() {
        return personsById;
    }

    /**
     * Εκτυπώνει όλα τα ονόματα και το φύλο τους (έλεγχος parsing).
     */
    public void printAllNamesAndGenders() {
        for (Person p : personsById.values()) {
            System.out.println(p.getName() + " (" + p.getGender() + ")");
        }
    }
}
