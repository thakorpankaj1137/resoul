package resoul.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import resoul.Models.UserMaster;
import resoul.ViewModels.UserViewModel;
import resoul.config.MailSetup;
import resoul.interfaces.UserMasterInterface;

@Controller
public class homecontroller {

    @Autowired
    private MailSetup mail;  // Make sure MailSetup is properly set up for sending emails
    @Autowired
    private UserMasterInterface _user;

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("user", new UserViewModel());  // Prepare an empty UserMaster object for the form
        return "main/home";  // Return the registration form view
    }

    @PostMapping("/home")
    public String HomePost(@Valid @ModelAttribute("user") UserViewModel u,
                           BindingResult result, Model model,HttpServletResponse response) {
    	int rowByEmail = _user.getRowByEmail(u.getUsrEmail());
    	if(rowByEmail==0)
    	{
    		String account = _user.createAccount(u);
        	String[] split = account.split("_");
        	System.out.println(account);
        	if(split[0].equals("Success"))
        	{
        		Cookie c = new Cookie("oid", split[1]);
        		c.setPath("/");
        		response.addCookie(c);
        		return "main/otpscreen";	
        	}
        	else {
        		model.addAttribute("errorMessage","Error Occurred");
        		return "main/home";
        	}
    	}
    	else {
    		model.addAttribute("errorMessage","Email id is already exist.");
    		return "main/home";
    	}
    	
    	
    	
    }
    
    
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("user", new UserViewModel());  // Prepare an empty UserMaster object for the form
        return "main/login";  // Return the registration form view
    }
    
    @PostMapping("/loginpost")
    public String loginPost(
    		Model model,
    		@RequestParam("email") String email,
    		@RequestParam("password") String password
    		) {
    	try {
    		UserMaster result = _user.login(email, password);
    		if(result==null)
    		{
    			model.addAttribute("errMsg","Invalid Credential");
    		}
    		else {
    			
    			return "redirect:/dashboard";
    		}
    	}
    	catch (Exception e) {
			model.addAttribute("errMsg","Error Occurred");
		}
        model.addAttribute("user", new UserViewModel());  // Prepare an empty UserMaster object for the form
        return "main/login";  // Return the registration form view
    }
    
    @PostMapping("/otp-verification")
    public String otp(Model model,@RequestParam("otpNo") int otpNo,HttpServletRequest request) {
    	Cookie[] cookies = request.getCookies();
    	String recordId="";
    	for (Cookie cookie : cookies) {
			if(cookie.getName().equals("oid")) {
				recordId=cookie.getValue();
			}
		}
    	String otpResponse = _user.verifyOtp(recordId, otpNo);
    	System.out.println("Otp Result = "+otpResponse);
        return "main/login";  // Return the registration form view
    }
}
