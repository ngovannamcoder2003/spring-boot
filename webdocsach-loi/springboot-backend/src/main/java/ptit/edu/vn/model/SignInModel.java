package ptit.edu.vn.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SignInModel {
    private String username;
    
    private String password;
}
