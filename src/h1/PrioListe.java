package h1;
import java.util.ArrayList;

public class PrioListe 
{
	ArrayList<Patient> myList;
	
	public PrioListe()
	{
		myList = new ArrayList<Patient>();
	}
	
	
	
	public void addPatient(Patient p)
	{
		if(myList.isEmpty())
		{
			myList.add(p);
			
		}
		else
		{
			int i = 0;
			while(i<myList.size() && myList.get(i).getprio()<p.getprio())
			{
				i++;
			}
			myList.add(i,p);
		}
	}
	
	
	
	public Patient getNextPatient()
	{
		Patient i;
		i = myList.get(0);
		myList.remove(0);
		return i;
	}
	
	public int getPosition(Patient p)
	{
		return myList.indexOf(p);
	}
	
	
}
