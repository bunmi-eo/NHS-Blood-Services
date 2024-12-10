package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.form.LoginForm;
import uk.ac.cardiff.group6.repositories.UserRepository;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

/**
 * Service for the authentication.
 */
@Service
public class AuthenticationService {
    private final UserRepository userRepository;

    /**
     * Constructor for the authentication service.
     * @param userRepository The user service.
     */
    @Autowired
    public AuthenticationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Register a user. (This is a stub method)
     * @param password The password.
     * @return The hashed password and salt.
     */
    public List<String> Register(String password) {
        // TODO: Change this method to actually register a user rather than to generate a salt and hash the password

        // Generate a salt
        String salt = generateSalt();

        // Hash the password
        String hashedPassword = hashPassword(password, salt);

        return List.of(hashedPassword, salt);
    }

    /**
     * Authenticate the user.
     * @param body The login form.
     * @return True if the user is authenticated, false otherwise.
     */
    public boolean authenticate(LoginForm body) {
        // Get the user
        var user = userRepository.findByEmail(body.getEmail());

        // Check if the user exists
        if (user == null) {
            return false;
        }

        // Check the password is not null
        if (user.getPassword() == null) {
            return false;
        }

        // Create a new BCrypt password encoder, to check the password
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Check the password
        return encoder.matches(body.getPassword() + user.getSalt(), user.getPassword());
    }

    /**
     * Hash the password with a salt.
     * @param password The password.
     * @param salt The salt.
     * @return The hashed password.
     */
    private String hashPassword(String password, String salt) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Combine the password and salt
        String saltedPassword = password + salt;

        // Hash the salted password
        return encoder.encode(saltedPassword);
    }

    /**
     * Generate a password salt.
     * @return The salt.
     */
    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}
