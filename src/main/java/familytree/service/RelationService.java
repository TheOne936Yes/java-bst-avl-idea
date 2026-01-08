package familytree.service;

import familytree.model.Person;
import familytree.repository.PersonRepository;

import java.util.Map;

/**
 * Υψηλού επιπέδου υπηρεσία για ανίχνευση συγγενικών σχέσεων.
 */
public class RelationService {

    private PersonRepository repository;
    private Map<String, Integer> nameToId;

    public RelationService(PersonRepository repository,
                           Map<String, Integer> nameToId) {
        this.repository = repository;
        this.nameToId = nameToId;
    }

    /**
     * Επιστρέφει τη συγγενική σχέση μεταξύ δύο ονομάτων.
     */
    public String relation(String nameA, String nameB) {

        Integer idA = nameToId.get(nameA);
        Integer idB = nameToId.get(nameB);

        if (idA == null || idB == null) {
            return "Ένα ή και τα δύο ονόματα δεν υπάρχουν στο σύστημα.";
        }

        Person a = repository.getPerson(idA);
        Person b = repository.getPerson(idB);

        if (repository.isFather(idA, idB)) {
            return nameA + " είναι πατέρας του/της " + nameB;
        }
        if (repository.isMother(idA, idB)) {
            return nameA + " είναι μητέρα του/της " + nameB;
        }
        if (repository.isChild(idA, idB)) {
            return nameA + " είναι παιδί του/της " + nameB;
        }
        if (repository.isSibling(idA, idB)) {
            return nameA + " είναι αδελφός/ή του/της " + nameB;
        }
        if (repository.isGrandparent(idA, idB)) {
            return nameA + " είναι παππούς/γιαγιά του/της " + nameB;
        }
        if (repository.isGrandchild(idA, idB)) {
            return nameA + " είναι εγγόνι του/της " + nameB;
        }
        if (repository.isFirstCousin(idA, idB)) {
            return nameA + " είναι πρώτο ξαδέρφι του/της " + nameB;
        }

        return "Δεν σχετίζονται.";
    }
}
