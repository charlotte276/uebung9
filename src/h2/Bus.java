package h2;

import java.util.ArrayList;
import java.util.Collections;



public class Bus {

	public ArrayList<Passenger>  passengers;
	
	public Bus () {
		
		 passengers = new ArrayList<>();
		
	}
	



public void enterBus(Passenger p) {
	passengers.add(p);
	}


private void exitBus() {
	 
		for ( int i= passengers.size()-1 ; i>-1; i--) {
		
			
			Passenger p = passengers.get(i);

		if (p.visited==p.planned){
			passengers.remove(i);
		}
			
			
		}
			
		
	}



public void nextStop(Passenger [] boarding) {
	for ( int i=0; i< passengers.size(); i++) {
		Passenger p = passengers.get(i);
        p.visited= p.visited+1;
	}
 
exitBus();
for (int i=0; i<boarding.length;i++) {
	Passenger p = boarding [i];
	passengers.add(p);
	
}
}

public void nextStop () {
	for ( int i=0; i< passengers.size(); i++) {
		Passenger p = passengers.get(i);
        p.visited= p.visited+1;
	}
 
exitBus();
	
}


public ArrayList <Passenger> findPassengersWithoutTickets(){
	 ArrayList<Passenger>  passengersWithoutTickets = new ArrayList<>();
	for ( int i= passengers.size()-1 ; i>-1; i--) {
		Passenger p = passengers.get(i);
	if (p.ticket == false) {
		passengers.remove(i);
		
		passengersWithoutTickets.add(p);
	
	}
	
	}
	Collections.reverse(passengersWithoutTickets);
	return passengersWithoutTickets;
	
}


public void transferPassengers(Bus otherBus, String [] passengerNames) {
	
	
	for ( int i=0; i< passengerNames.length; i++) {
		for (int a=0; a<this.passengers.size (); a++) {
			Passenger p =this.passengers.get(a);
			if (p.name.equals(passengerNames[i])) {
			this.passengers.remove(a);
			otherBus.passengers.add(p);
			break;
		}}
	}
}


}
		
	






