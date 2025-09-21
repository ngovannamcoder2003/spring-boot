package ptit.edu.vn.model;


import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SignUpModel {
    private String fullName;
    
    private String username;
    
    private String email;

    private String password;
}
