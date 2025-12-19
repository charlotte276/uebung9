package h1;
import java.util.ArrayList;


public class PrioListe {

	
	public ArrayList<Patient>  myList = new ArrayList<>();
	
	public void addPatient ( Patient p) {
		
		int prio = p.prio;
		
		if (myList.size()==0) {
			myList.add(0, p );
			return;}
		for (int i =0; i < myList.size (); i++) {
			
		
		    if (prio < myList.get(i).prio) {
		    	myList.add(i, p);
		    	return;
		    }
		    
		    }
		myList.add(p);
		
		}
	
	
	
	public Patient getNextPatient () {
		if (myList.isEmpty()) {
	        return null;}
		Patient p = myList.get(0);
		myList.remove(0);
		return p;
		
		
		}
	
	
	
	
	public int getPosition (Patient p) {
		
		for (int i =0; i < myList.size (); i++) {
			if (myList.get(i)==p) {
				return i;
				
			}
	}
		return -1;
	}}

	


	

