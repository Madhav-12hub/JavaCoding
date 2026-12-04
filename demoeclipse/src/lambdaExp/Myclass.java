package lambdaExp;

public class Myclass {
	public static void main(String[] args) {
		Runnable runnable=()-> {
			for(int i=0;i<=10;i++) {
				System.out.println("Hello " +i);
				}
		};
		
		Thread Childthread =new Thread(runnable);
		Childthread.run();
	

	}

}
