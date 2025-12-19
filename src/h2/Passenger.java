package h2;


public class Passenger 
{

	String name;
	int planned, visited;
	boolean ticket;
	
	 Passenger(String name, int planned, boolean ticket)
	 {
		 
		 this.name=name;
		 this.planned=planned;
		 this.ticket=ticket;
		 visited=0;
	 }
	
	
	 
	 public int getp()
	 {
		 return planned;
	 }
	 
	 
	 public int getv()
	 {
		 return visited;
	 }
	 
	 public void plus()
	 {
		 visited=visited+1;
	 } 
	 

	 public boolean gett()
	 {
		 return ticket;
	 }
	 
	 public String getname()
	 {
		 return name;
	 }
	 
}
