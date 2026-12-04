package InheritanceTasks;

public class Laptop extends Device {
	
	int Ram;
	String processor;
	
	public int getRam() {
		return Ram;
	}
	public void setRam(int ram) {
		Ram = ram;
	}
	public String getProcessor() {
		return processor;
	}
	public void setProcessor(String processor) {
		this.processor = processor;
	}
	
	void RunId() {
		System.out.println("Running the code.!");
	}
	void compilecode() {
		System.out.println("Code is Compiled.!");
	}
	
	@Override
	void displayDetails(){
		System.out.println("The Device Ram : " +Ram);
		System.out.println("The Device Processor : " +processor);
		
	}
}
