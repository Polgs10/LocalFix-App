package backend.polgs.LocalFix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import backend.polgs.LocalFix.config.FileStorageService;
import backend.polgs.LocalFix.domain.entity.UserEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.AuthResponse;
import backend.polgs.LocalFix.model.LoginRequest;
import backend.polgs.LocalFix.model.RegisterRequest;
import backend.polgs.LocalFix.model.UpdateUserRequest;
import backend.polgs.LocalFix.model.UserDetailsResponse;
import backend.polgs.LocalFix.service.UserService;

@RestController
@RequestMapping("/api/users")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService userService;
    @Autowired
    private final FileStorageService fileStorageService;

    public UserController(UserService userService, FileStorageService fileStorageService) {
        this.userService = userService;
        this.fileStorageService = fileStorageService;
    }

    @PostMapping(value = "/register-with-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserEntity>> registerWithImage(
            @RequestPart("userData") String userDataStr,
            @RequestPart("profileImage") MultipartFile profileImage) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.createWithImage(userDataStr, profileImage));
    }

    @PutMapping(value = "/{userId}/update-profile-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Boolean> updateProfileImage(
            @PathVariable Long userId,
            @RequestPart("profileImage") MultipartFile profileImage) {
        
        try {
            String fileName = fileStorageService.storeFile(profileImage);
            return ResponseEntity.ok(this.userService.updateProfileImage(userId, fileName));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(false);
        }
    }

    @GetMapping("/{userId}/profile-image")
    public ResponseEntity<String> getProfileImage(@PathVariable Long userId) {
        String imagePath = userService.getProfileImagePath(userId);
        if (imagePath != null && !imagePath.isEmpty()) {
            return ResponseEntity.ok(imagePath);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(this.userService.login(request.getEmail(), request.getPassword()));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserEntity>> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.create(request));
    }

    @GetMapping("/username/{email}")
    public ResponseEntity<String> getUsername(@PathVariable String email) {
        return ResponseEntity.ok(this.userService.getUsername(email));
    }
    
    @GetMapping("/id/{username}")
    public ResponseEntity<Long> getUserId(@PathVariable String username) {
        
        return ResponseEntity.ok(this.userService.getUserId(username));
    }

    @GetMapping("/details/{userId}")
    public ResponseEntity<UserDetailsResponse> getUserDetails(@PathVariable Long userId) {
        return ResponseEntity.ok(this.userService.getUserDetails(userId));
    }

    @GetMapping("/professional/{username}")
    public ResponseEntity<ApiResponse<Boolean>> isProfessional(@PathVariable String username) {
        return ResponseEntity.ok(this.userService.isProfessional(username));
    }

    @GetMapping("/professional/id/{username}")
    public ResponseEntity<ApiResponse<Long>> getProfessionalId(@PathVariable String username) {
        return ResponseEntity.ok(this.userService.getProfessionalIdByUsername(username));
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<Boolean> updateUser(@PathVariable Long userId, @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(this.userService.update(userId, request));
    }

    @GetMapping("/check-username/{username}")
    public ResponseEntity<Boolean> checkUsernameExists(@PathVariable String username) {
        return ResponseEntity.ok(userService.existsByUsername(username));
    }

    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        return ResponseEntity.ok(userService.existsByEmail(email));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
