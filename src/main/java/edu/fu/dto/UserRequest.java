package edu.fu.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {
    private String fullName;
    private String email;
    private String password;
    private String confirmPassword;
}
