package com.khanhduy.grocerystore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import com.khanhduy.grocerystore.entity.User;
import com.khanhduy.grocerystore.entity.enums.Role;
import com.khanhduy.grocerystore.exception.UsernameAlreadyExistsException;
import com.khanhduy.grocerystore.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@Profile("dev & !prod")
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.dev.owner.username}")
    private String ownerUsername;

    @Value("${app.dev.owner.password}")
    private String ownerPassword;

    @Value("${app.dev.staff.username}")
    private String staffUsername;

    @Value("${app.dev.staff.password}")
    private String staffPassword;

    @Override
    @Transactional
    public void run(String... args) {
        Assert.hasText(ownerUsername, "Chưa cấu hình DEV_OWNER_USERNAME");
        Assert.hasText(staffUsername, "Chưa cấu hình DEV_STAFF_USERNAME");
        Assert.isTrue(!ownerUsername.strip().equalsIgnoreCase(staffUsername.strip()),
                "OWNER và STAFF phải có username khác nhau");

        createUserIfNotExists(ownerUsername.strip(), ownerPassword, "Đinh Khánh Duy", Role.OWNER);
        createUserIfNotExists(staffUsername.strip(), staffPassword, "Nhân viên A", Role.STAFF);
    }

    private void createUserIfNotExists(String username, String password, String name, Role role) {
        var existing = userRepository.findByUsername(username);
        if (existing.isPresent()) {
            if (existing.get().getRole() != role) {
                throw new UsernameAlreadyExistsException("Username đã tồn tại");
            }
            log.info("Tài khoản mẫu {} đã tồn tại, giữ nguyên dữ liệu", role);
            return;
        }

        Assert.hasText(password, "Thiếu mật khẩu tạo tài khoản mẫu " + role);
        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .name(name)
                .role(role)
                .active(true)
                .build();

        userRepository.save(user);
        log.info("Đã thêm tài khoản mẫu {}", role);
    }
}
