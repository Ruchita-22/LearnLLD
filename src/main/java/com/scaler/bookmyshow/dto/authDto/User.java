package com.scaler.bookmyshow.dto.authDto;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class User {
    private String email;
    private String password;
    private Set<Role> roles = new HashSet();
}
