package encapsulationconcept;

public class SensitiveInformation {
	
	private String emailid = "www.goole.com";
	
	public String getEmailId() {
		return emailid;
		
	}
	
	public void setEmailId(String emailid) {
		
		this.emailid = emailid;
	//	return emailid;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SensitiveInformation si = new SensitiveInformation();
		si.setEmailId("jerry@gjhbdjh.com");
		System.out.println(si.getEmailId());
	}

}
