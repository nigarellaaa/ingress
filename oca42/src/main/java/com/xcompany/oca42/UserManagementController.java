package com.xcompany.oca42;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;

// service ve endpointlerden ibaretdir
@RestController
@RequestMapping("/users")
public class UserManagementController {

    // DB repository
    private final UserRepository userRepository;

    public UserManagementController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // bütün user-ləri gətir
    @GetMapping
    public List<ResponseDto> getUsers() {
        return userRepository.findAll().stream()
                .map(userEntity -> new ResponseDto(userEntity.getName(), userEntity.getId()))
                .toList();
    }

    // id-yə görə user gətir
    @GetMapping("/{id}")
    public ResponseDto getUser(@PathVariable long id) {
        Optional<UserEntity> user = userRepository.findById(id);
        user.orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
        return new ResponseDto(user.get().getName(), user.get().getId());
    }

    // yeni user əlavə et


    // mövcud user-i update et
    @PutMapping("/contact/{id}")
    public void updateUser(
            @PathVariable Long id,
            @RequestBody UserUpdateRequestDto request) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
        user.setName(request.getName());
        userRepository.save(user); // DB-də dəyişiklikləri saxla
    }

    // user-i sil
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User with id " + id + " not found");
        }
        userRepository.deleteById(id); // DB-dən sil
    }
}


