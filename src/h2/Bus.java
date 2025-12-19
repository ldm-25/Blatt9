package h2;
import java.util.ArrayList;


public class Bus 
{
	ArrayList<Passenger> passengers;
	
	public Bus()
	{
		passengers=new ArrayList<Passenger>();
	}
	
	public void enterBus(Passenger p)
	{
		passengers.add(passengers.size(),p);
	}
	
	private void exitBus()
	{
		int i;
		i=passengers.size()-1;
			while(i>=0)
			{
				if(passengers.get(i).getv()==passengers.get(i).getp())
				{
					passengers.remove(i);
				}
				
				i--;
			}
	}
	
	
	public void nextStop(Passenger[] boarding)
	{
		int i,j;
		for(i=0;i<passengers.size()-1;i++)
		{
			passengers.get(i).plus();
		}
		
		
		exitBus();
		
		for(j=0;j<boarding.length;j++)
		{
			passengers.add(boarding[j]);
		}
	}
	
	
	
	public void nextStop()
	{
		int i;
		for(i=0;i<passengers.size()-1;i++)
		{
			passengers.get(i).plus();
		}
		
		
		exitBus();
		
	}
	
	
	public ArrayList<Passenger> findPassengersWithoutTickets()
	{
		ArrayList<Passenger> sf;
		sf = new ArrayList<Passenger>();
		
		
		int i;
		i=passengers.size()-1;
			while(i>=0)
			{
				if(passengers.get(i).gett()==false)
				{
					sf.add(0,passengers.get(i));
					passengers.remove(i);
				}
				
				i--;
			}
		
		
		return sf;
		
	}
	
	
	public void transferPassengers(Bus otherBus,String[] passengerNames)
	{
		
		int i,j,p;
		p=otherBus.passengers.size();
		i=passengers.size()-1;
			while(i>=0)
			{
				for(j=0;j<passengerNames.length;j++)
				{
				if(passengers.get(i).getname().equals(passengerNames[j]))
				{
					otherBus.passengers.add(p,passengers.get(i));
					passengers.remove(i);
				}
				}
				
				i--;
			}
		
	}
	
	
	
}
