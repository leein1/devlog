package kr.leeinwon.devlog.domain.user;


import kr.leeinwon.devlog.global.exception.ConflictException;
import kr.leeinwon.devlog.security.JwtProvider;
import kr.leeinwon.devlog.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;



    @Transactional
    public UserResponse signup(SignupRequest signupRequest){
        String email = signupRequest.getEmail();

        if( userRepository.existsByEmailAndProvider(email,Provider.LOCAL)){
            throw new ConflictException("이미 가입된 이메일입니다");
        }
        String encoded = passwordEncoder.encode(signupRequest.getPassword());
        User user = User.ofLocal(email,encoded,signupRequest.getNickname());
        return new UserResponse(userRepository.save(user));
    }


    public LoginResponse login(LoginRequest loginRequest){

        Authentication a = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword())
        );
        UserPrincipal up = (UserPrincipal) a.getPrincipal();
        String accessToken = jwtProvider.createAccessToken(up);

        return new LoginResponse(accessToken);
    }
}
