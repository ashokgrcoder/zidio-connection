package com.zidio_connection_DTO;

import com.zidio_connection_Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequestDTO {

    private String userName;
    private String userEmail;

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getUserName() {return userName;}
    public void setUserName(String userName) {this.userName = userName;}
    public String getUserEmail() {return userEmail;}
    public void setUserEmail(String userEmail) {this.userEmail = userEmail;}
    public Role getRole() {return role;}
    public void setRole(Role role) {this.role = role;}

    private String password;
    private Role role;

}

