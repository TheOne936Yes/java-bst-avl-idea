package familytree.cli;

import familytree.model.Person;
import familytree.repository.PersonRepository;
import familytree.service.RelationService;

import java.util.HashMap;
import java.util.Map;

/**
 * CLI για έλεγχο συγγενικών σχέσεων.
 */
public class Main {

    public static void main(String[] args) {

        if (args.length != 3 || !args[0].equalsIgnoreCase("relation")) {
            System.out.println("Χρήση:");
            System.out.println("java -jar app.jar relation \"Όνομα1\" \"Όνομα2\"");
            return;
        }

        // ===================== MOCK DATA =====================
        // (Στο τελικό project αυτό θα έρχεται από CSV)

        PersonRepository repo = new PersonRepository();
        Map<String, Integer> nameToId = new HashMap<>();

        Person p1 = new Person(1, "Γιώργος", null, null, 2);
        Person p2 = new Person(2, "Μαρία", null, null, 1);
        Person p3 = new Person(3, "Νίκος", 1, 2, null);
 

        repo.addPerson(p1);
        repo.addPerson(p2);
        repo.addPerson(p3);

        nameToId.put("Γιώργος", 1);
        nameToId.put("Μαρία", 2);
        nameToId.put("Νίκος", 3);

        // ===================== RELATION =====================

        RelationService service = new RelationService(repo, nameToId);

        String nameA = args[1];
        String nameB = args[2];

        String result = service.relation(nameA, nameB);
        System.out.println(result);
    }
}
