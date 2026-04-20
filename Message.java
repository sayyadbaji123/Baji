package Codegnan;

public class Message extends Thread {
 
	
	private boolean isMessageAvailable=false;
	
	public synchronized void write()
	
	{
			
		try {
		while(isMessageAvailable)
		{
			
				wait();
				
		}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("writing msg");
			isMessageAvailable=true;
			notify();
							
		}
	
	public synchronized void read()

{
		try {
			
		
	while(!isMessageAvailable)
	{
		wait();
	}
		
	System.out.println("Reads the message");
	isMessageAvailable=false;
	notifyAll();
	
	
	
} catch(InterruptedException e)
		
		
{
	e.printStackTrace();
	
}
		
}
}

