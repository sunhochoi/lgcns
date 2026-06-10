package com.lgcns.pipeline.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegistDTO {
    @Email
    @NotBlank
    private String email;

    @Size(min=8 ,max =20, message = "비밀번호는 8자 이상 20자 이하로 해주세요")
    private String passwd;

    @NotBlank
    private String name;
}
