package resoul.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSetup {

	@Autowired
	private JavaMailSender mailSender;
	
	public MailSetup(JavaMailSender jms) {
		mailSender=jms;
	}
	
	public String sendMail(String email,String textMsg) {
		String response;
		try {
			SimpleMailMessage msg = new SimpleMailMessage();
			msg.setFrom("jvmng31@gmail.com");
			msg.setTo(email);
			msg.setSubject("Test Mail");
			msg.setText(textMsg);
			mailSender.send(msg);
			System.out.println("Mail send successfully");
			response = "Success";
		}
		catch (Exception e) {
			// TODO: handle exception
			response="Error in sending mail => "+e.getMessage();
		}
		return response;
	}
	
}
