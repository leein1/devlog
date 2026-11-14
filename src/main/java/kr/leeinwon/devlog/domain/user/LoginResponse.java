package kr.leeinwon.devlog.domain.user;

import kr.leeinwon.devlog.security.UserPrincipal;
import lombok.Getter;

@Getter
public class LoginResponse {

    private final Long id;
    private final String email;
    private final Role role;

    public LoginResponse(UserPrincipal userPrincipal) {
        this.id = userPrincipal.getId();
        this.email = userPrincipal.getEmail();
        this.role = userPrincipal.getRole();
    }
}
