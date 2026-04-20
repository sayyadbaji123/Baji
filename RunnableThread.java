package Codegnan;

public class RunnableThread implements Runnable{
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(Thread.currentThread().getName()+""+i);

			try {
			Thread.sleep(500);//1000 ms or 1 sec
			}catch(InterruptedException e) {
			
			   e.printStackTrace();
			}
			
			
			
		}
	}

	
}
