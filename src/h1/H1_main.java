package h1;

public class H1_main {
	public static void main(String[] args) {
		
		 PrioListe liste = new PrioListe();

	        Patient p1 = new Patient("Anna", 1);
	        Patient p2 = new Patient("Bob", 10);
	        Patient p3 = new Patient("Clara", 5);

	        liste.addPatient(p1);
	        liste.addPatient(p2);
	        liste.addPatient(p3);

	        
	        for (int i = 0; i < liste.myList.size(); i++) {
	            Patient p = liste.myList.get(i);
	            System.out.println(i + ": " + p.name + " (Prio " + p.prio + ")");
	        }

	        
	        Patient next = liste.getNextPatient();
	        System.out.println("Nächster Patient: " + next.name + " (Prio " + next.prio + ")");

	        
	        System.out.println("Position von Bob: " + liste.getPosition(p2));
	    }
	}