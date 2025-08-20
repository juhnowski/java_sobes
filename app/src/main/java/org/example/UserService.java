package org.example;
import java.util.Optional;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }		    

    public Optional<String> getUserNameById(Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.map(User::getName);
    }			        
}

