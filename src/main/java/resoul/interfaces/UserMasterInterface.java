package resoul.interfaces;

import resoul.Models.UserMaster;
import resoul.ViewModels.UserViewModel;

public interface UserMasterInterface {
	
	public String createAccount(UserViewModel u);
	public String verifyOtp(String id,int otp);
	public int getRowByEmail(String email);
	public UserMaster login(String a,String b);

}
