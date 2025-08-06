package seu.lab11.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seu.lab11.Api.ApiExcpection;
import seu.lab11.Model.User;
import seu.lab11.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        if (user.getRegistrationDate() == null) {
            user.setRegistrationDate(LocalDate.now());
        }
        userRepository.save(user);
    }

    public void updateUser(Integer id ,User user) {
        User user1 = userRepository.findUserById(id);
        if(user1 == null) {
            throw new ApiExcpection("User not found");
        }
        user1.setUsername(user.getUsername());
        user1.setPassword(user.getPassword());
        user1.setEmail(user.getEmail());
        userRepository.save(user1);
    }


    public void deleteUser(Integer id) {
        User user = userRepository.findUserById(id);
        if(user == null) {
            throw new ApiExcpection("User not found");
        }
        userRepository.delete(user);
    }


    //Extra
    public User getUserByUsername(String username) {
        User user = userRepository.findUserByUsername(username);
        if(user == null) {
            throw new ApiExcpection("User not found");
        }
        return user;
    }

    public User getUserByEmail(String email) {
        User user = userRepository.getUserByEmail(email);
        if(user == null) {
            throw new ApiExcpection("User not found");
        }
        return user;
    }
}
