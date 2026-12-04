
public class BugTracker {
	
	int bugid;
	String applicationName;
	String bugTitle;
	String servity;
	boolean Priority;
	String status;
	String assignedDeveloper;
	
	public int getBugId() {
		return bugid;
	
	}
	
	public String getApplicationName(){
		return applicationName;
		
	}
	
	public String getBugTitle() {
		return bugTitle;
	}
	public String getServity() {
		if(servity.equals("High")) {
			return "High";
			
		}
		return "Low";
		
	}
	public boolean getPriority() {
		return true;
	}
	
	public String getStatus() {
		return status;
	}
	
	public String getassignedDeveloper() {
		return assignedDeveloper;
	}
	
	public void assignedToDeveloper(int bugid,String developerName) {
		
		if(this.bugid==bugid) {
			assignedDeveloper=developerName;
			UpdateStatus("In Development");
			
		}	
		
	}
	
	 void UpdateStatus(String NewStatus) {
		status=NewStatus;
	}
	
	 
	
	public static void main(String[] args) {
		BugTracker obj=new BugTracker();
		obj.bugid=101;
		System.out.println("The BugId : " + obj.getBugId());
		
		obj.applicationName="SmartTracking";
		System.out.println("The ApplicationName : " + obj.getApplicationName());
		
		obj.bugTitle="ExceptionBug";
		System.out.println("The BugTitle : " +obj.getBugTitle());
		
		obj.servity="High";
		System.out.println("The Servity : " +obj.getServity());
		
		obj.Priority=false;
		System.out.println("The Priority :" +obj.getPriority());
		
		obj.status="False";
		System.out.println("The Status :" +obj.getStatus());
		
		obj.assignedDeveloper="Madhav";
		System.out.println("The Assigneddeveloper :" +obj.getassignedDeveloper());
		
		obj.assignedToDeveloper(101, "Madhav");
		
		System.out.println("the Status: " +obj.getStatus());
		
		
		
		

}
}
