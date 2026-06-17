package edu.fu.service;

import edu.fu.config.MailConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;
    @Override
    public void sentOtp(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Mã xác thực tài khoản của bạn");
        message.setText("Chào bạn , mã xác thực tài khoản của bạn là "+otp+"\nMã này có hiệu lực trong 5 phút");
        mailSender.send(message);
    }
}
