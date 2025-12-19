package h2;

public class H2_main 
{

	    public static void main(String[] args) 
	    {

	        Bus busA = new Bus();
	        Bus busB = new Bus();

	        // Passagiere anlegen
	        Passenger anna  = new Passenger("Anna", 2, true);
	        Passenger ben   = new Passenger("Ben", 1, false);
	        Passenger clara = new Passenger("Clara", 3, true);
	        Passenger dora  = new Passenger("Dora", 2, false);

	        System.out.println("=== Test enterBus ===");
	        busA.enterBus(anna);
	        busA.enterBus(ben);
	        busA.enterBus(clara);
	        System.out.println("Bus A: Anna, Ben, Clara\n");

	        System.out.println("=== Test nextStop(boarding) ===");
	        Passenger[] boarding = { dora };
	        busA.nextStop(boarding);   // alle visited++, Ben steigt aus (visited=1, planned=1)
	        System.out.println("Erwartet: Anna, Clara, Dora");
	        for (Passenger p : busA.passengers) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println("\n");

	        System.out.println("=== Test nextStop() ohne boarding ===");
	        busA.nextStop();  // alle visited++, Anna steigt aus (visited=2, planned=2)
	        System.out.println("Erwartet: Clara, Dora");
	        for (Passenger p : busA.passengers) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println("\n");

	        System.out.println("=== Test findPassengersWithoutTickets ===");
	        var removed = busA.findPassengersWithoutTickets(); // Dora hat kein Ticket
	        System.out.println("Erwartet entfernt: Dora");
	        for (Passenger p : removed) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println();

	        System.out.println("Bus A jetzt (erwartet: Clara):");
	        for (Passenger p : busA.passengers) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println("\n");

	        System.out.println("=== Test transferPassengers ===");
	        // Clara soll in Bus B umsteigen
	        String[] toTransfer = { "Clara" };
	        busA.transferPassengers(busB, toTransfer);

	        System.out.println("Bus A (erwartet leer):");
	        for (Passenger p : busA.passengers) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println();

	        System.out.println("Bus B (erwartet: Clara):");
	        for (Passenger p : busB.passengers) {
	            System.out.print(p.getname() + " ");
	        }
	        System.out.println();
	    }

	
}
