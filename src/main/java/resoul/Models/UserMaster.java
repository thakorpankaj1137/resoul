package resoul.Models;

import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.*;

public class UserMaster {

    @Id
    private String usrId;

    @NotBlank(message = "Please enter your name")
    @Size(min = 3, max = 15, message = "Name must be 3-15 characters long")
    private String usrName;

    @NotBlank(message = "Please enter your email")
    @Email(message = "Please enter a valid email address")
    private String usrEmail;

    @NotBlank(message = "Please enter your password")
    private String usrPassword;

    private int usrOtp;
    private boolean usrStatus;
    
    

    public UserMaster(String usrId,
			@NotBlank(message = "Please enter your name") @Size(min = 3, max = 15, message = "Name must be 3-15 characters long") String usrName,
			@NotBlank(message = "Please enter your email") @Email(message = "Please enter a valid email address") String usrEmail,
			@NotBlank(message = "Please enter your password") String usrPassword, int usrOtp, boolean usrStatus) {
		super();
		this.usrId = usrId;
		this.usrName = usrName;
		this.usrEmail = usrEmail;
		this.usrPassword = usrPassword;
		this.usrOtp = usrOtp;
		this.usrStatus = usrStatus;
	}

    
	// Getters and Setters

    public UserMaster() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getUsrId() {
		return usrId;
	}


	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}


	public String getUsrName() {
		return usrName;
	}


	public void setUsrName(String usrName) {
		this.usrName = usrName;
	}


	public String getUsrEmail() {
		return usrEmail;
	}


	public void setUsrEmail(String usrEmail) {
		this.usrEmail = usrEmail;
	}


	public String getUsrPassword() {
		return usrPassword;
	}


	public void setUsrPassword(String usrPassword) {
		this.usrPassword = usrPassword;
	}


	public int getUsrOtp() {
		return usrOtp;
	}


	public void setUsrOtp(int usrOtp) {
		this.usrOtp = usrOtp;
	}


	public boolean isUsrStatus() {
		return usrStatus;
	}


	public void setUsrStatus(boolean usrStatus) {
		this.usrStatus = usrStatus;
	}


	
}