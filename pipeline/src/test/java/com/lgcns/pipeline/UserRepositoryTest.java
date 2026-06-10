package com.lgcns.pipeline;

import com.lgcns.pipeline.user.User;
import com.lgcns.pipeline.user.UserRepository;
import com.lgcns.pipeline.user.UserRole;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.annotation.Rollback;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;



@SpringBootTest
@Transactional
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Rollback(false)
public class UserRepositoryTest {

    private static final String email = "1203sunho@naver.com";
    private static final String passWord = "최선호";
    private static final String name = "최선호";

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

//    @Autowired
//    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Test
    @Order(1)
    void addTest() {
        Long orgCount = repository.count();
        User user = User.builder()
                .email(email)
                .passwd(passwordEncoder.encode(passWord))
                .name(name)
                .build()
                .addRole(UserRole.ROLE_USER)
                .addRole(UserRole.ROLE_ADMIN);

        User newer = repository.save(user);
        assertThat(repository.count()).isGreaterThan(orgCount);
        assertThat(newer.getId()).isNotNull();
        //assertThat(repository.count()).isGreaterThan(limit - 1);
    }



    @Test
    @Order(2)
    void getWithRoles() {

        User user = repository.getWithRoles(email).orElseThrow();
        assertThat(user.getEmail()).isEqualTo(email);
        assertThat(user.getRoles()).containsAll(List.of(UserRole.ROLE_USER, UserRole.ROLE_ADMIN));
    }

    @Test
    @Order(3)
    void deleteUser() {
        long orgCnt = repository.count();
        User user = repository.findByEmail(email).orElseThrow();
        repository.delete(user);
        assertThat(repository.count()).isLessThan(orgCnt);
        //System.out.println("passwordEncoder.encode(pwd) = " + passwordEncoder.encode(pwd));
    }

}
