package edu.fu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;
@Service
@RequiredArgsConstructor
public class OtpService {
    public String generateOtp(){
        Random rand = new Random();
        return String.format("%06d", rand.nextInt(1000000));
    }
}
