package resoul.services;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import resoul.Models.UserMaster;
import resoul.Repository.UserMasterRepository;
import resoul.ViewModels.UserViewModel;
import resoul.config.MailSetup;
import resoul.interfaces.UserMasterInterface;

@Service
public class UserMasterService implements UserMasterInterface {

	@Autowired 
	public UserMasterRepository _userRepo;
	@Autowired
	public MailSetup _mail;
	
	@Override
	public String createAccount(UserViewModel u) {
		String response="";
		try {
			UserMaster us = new UserMaster();
			us.setUsrEmail(u.getUsrEmail());
			us.setUsrName(u.getUsrName());
			us.setUsrPassword(u.getUsrPassword());
			Random r = new Random();
			int otpNo = r.nextInt(111111,999999);
			us.setUsrOtp(otpNo);
			us.setUsrStatus(false);
			UserMaster save = _userRepo.save(us);
			String message = "Your OTP Code is "+otpNo;
			_mail.sendMail(u.getUsrEmail(), message);
			
			
			response="Success_"+save.getUsrId();
		}
		catch (Exception e) {
			// TODO: handle exception
			response="Error";
		}
		return response;
	}

	@Override
	public String verifyOtp(String id, int otp) {
		String response="";
		try {
			UserMaster byUsrId = _userRepo.findByUsrId(id);
			if(byUsrId!=null)
			{
				if(byUsrId.getUsrOtp() == otp)
				{
					byUsrId.setUsrStatus(true);
					byUsrId.setUsrOtp(000000);
					_userRepo.save(byUsrId);
					response="Your account is activated";
				}
			}
			else {
				response="Invalid User";
			}
			response="Success";
		}
		catch (Exception e) {
			response="OTP Verification is failed";
		}
		return response;
	}

	@Override
	public int getRowByEmail(String email) {
		int size = _userRepo.findByUsrEmail(email).size();
		return size;
	}

	@Override
	public UserMaster login(String a, String b) {
		UserMaster u = new UserMaster();
		try {
			UserMaster result = _userRepo.findByUsrEmailAndUsrPassword(a, b);
			return result;
		}
		catch (Exception e) {
			return u;
			// TODO: handle exception
		}
	}
	
	

}
