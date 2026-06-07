package authorization.Config.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


    @Configuration
    @EnableGlobalMethodSecurity (prePostEnabled = true) // turns on method-level security
    //@PreAuthorize, @PostAuthorize, @PreFilter, @PostFilter

    public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
                    .httpBasic()
                    .and()
                    .authorizeRequests().anyRequest().authenticated()
                    .and()
                    .build();
        }

        @Bean
        public UserDetailsService userDetailsService() {

            UserDetails u1 = User.withUsername("jo")
                    .password(passwordEncoder().encode("12345"))
                    .authorities("read")
                    .build();

            InMemoryUserDetailsManager uds = new InMemoryUserDetailsManager();

            UserDetails u2 = User.withUsername("rooz")
                    .password(passwordEncoder().encode("123"))
                    .authorities("write")
                    .build();

            uds.createUser(u1);
            uds.createUser(u2);

            return uds;
        }
        @Bean
        PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder(); }

    }

