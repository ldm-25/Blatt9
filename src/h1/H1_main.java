package h1;

public class H1_main 
{
	
	public static void main(String[] args) 
	{

        PrioListe liste = new PrioListe();

        // Patienten anlegen
        Patient A = new Patient("A", 1); 
        Patient B = new Patient("B", 10);
        Patient C = new Patient("C", 5);
        Patient D = new Patient("D", 7);

        // Test 1: addPatient
        System.out.println("=== Test addPatient ===");
        liste.addPatient(A); // prio 1
        liste.addPatient(B); // prio 10
        liste.addPatient(C); // prio 5
        liste.addPatient(D); // prio 7

        System.out.println("Erwartet: A, C, D, B");
        System.out.print("Liste:   ");
        for (Patient p : liste.myList) {
            System.out.print(p.name + "(" + p.prio + ") ");
        }
        System.out.println("\n");

        // Test 2: getPosition
        System.out.println("=== Test getPosition ===");
        System.out.println("Position von D (erwartet 2): " + liste.getPosition(D));
        System.out.println("Position von B (erwartet 3): " + liste.getPosition(B));
        System.out.println("Position von X (erwartet -1): " + liste.getPosition(new Patient("X", 99)));
        System.out.println();

        // Test 3: getNextPatient
        System.out.println("=== Test getNextPatient ===");
        Patient next = liste.getNextPatient();
        System.out.println("Erwartet: A");
        System.out.println("Zurückgegeben: " + next.name);

        System.out.print("Liste nach getNextPatient (erwartet: C, D, B): ");
        for (Patient p : liste.myList) {
            System.out.print(p.name + "(" + p.prio + ") ");
        }
        System.out.println();
    }

	
}
