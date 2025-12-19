package h2;

import java.util.ArrayList;

public class H2_main {
	public static void main(String[] args) {

		Passenger pa1 = new Passenger("Anna", 2, true);
		Passenger pa2 = new Passenger("Ben", 1, false);
		Passenger pa3 = new Passenger("Clara", 3, true);

		// Bus erstellen
		Bus bus1 = new Bus();
		Bus bus2 = new Bus();

		// Passagiere einsteigen lassen
		bus1.enterBus(pa1);
		bus1.enterBus(pa2);
		bus1.enterBus(pa3);

		// Status nach Einsteigen
		System.out.println("Passagiere im Bus1 nach Einsteigen:");
		for (Passenger p : bus1.passengers) {
		    System.out.println(p.name + " (visited: " + p.visited + ", planned: " + p.planned + ")");
		}

		// Nächste Haltestelle
		bus1.nextStop();
		System.out.println("Nach nächster Haltestelle:");
		for (Passenger p : bus1.passengers) {
		    System.out.println(p.name + " (visited: " + p.visited + ")");
		}

		// Passagiere ohne Ticket entfernen
		ArrayList<Passenger> removed = bus1.findPassengersWithoutTickets();
		System.out.println("Passagiere ohne Ticket entfernt:");
		for (Passenger p : removed) {
		    System.out.println(p.name);
		}


		String[] toTransfer = {"Anna", "Clara"};
		bus1.transferPassengers(bus2, toTransfer);
		System.out.println("Bus1 nach Transfer:");
		for (Passenger p : bus1.passengers) {
		    System.out.println(p.name);
		}
		System.out.println("Bus2 nach Transfer:");
		for (Passenger p : bus2.passengers) {
		    System.out.println(p.name);
		}	
		
}
}