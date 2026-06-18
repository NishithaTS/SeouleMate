package com.seoulmate.app.config;

import com.seoulmate.app.model.*;
import com.seoulmate.app.repository.UserRepository;
import com.seoulmate.app.service.AuthService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final AuthService authService;
    public DataSeeder(UserRepository userRepository, AuthService authService) {
        this.userRepository = userRepository; this.authService = authService;
    }
    @Override public void run(String... args) {
        if (userRepository.count() > 0) return;
        AppUser admin = make("Admin", "admin@seoulmate.com", "admin123", 28, "Female", "Seoul", "Korean", "MBA", "Founder", "Korean", "Advanced", "Open", "Modern family background", "Travel, K-drama, startups", "Within 1 year", "Balanced", true, "/css/avatar1.svg");
        admin.setRole(UserRole.ADMIN); admin.setVerified(true); admin.setFamilyApproved(true); authService.register(admin);
        AppUser u1 = make("Minji Kim", "minji@example.com", "1234", 24, "Female", "Seoul", "Korean", "BTech", "Designer", "Korean", "Native", "Open", "Warm and supportive family", "Music, cafes, photography", "After career", "Modern", true, "/css/avatar2.svg"); u1.setVerified(true); authService.register(u1);
        AppUser u2 = make("Arjun Rao", "arjun@example.com", "1234", 26, "Male", "Bangalore", "Indian", "BTech", "Software Engineer", "English", "Beginner", "Hindu", "Close-knit family", "Korean food, coding, gym", "After career", "Balanced", true, "/css/avatar3.svg"); u2.setVerified(true); u2.setFamilyApproved(true); authService.register(u2);
        AppUser u3 = make("Jiho Park", "jiho@example.com", "1234", 27, "Male", "Seoul", "Korean", "MBA", "Marketing Manager", "Korean", "Native", "Open", "Traditional yet modern family", "Travel, reading, hiking", "Within 1 year", "Balanced", true, "/css/avatar4.svg"); authService.register(u3);
    }
    private AppUser make(String name, String email, String password, int age, String gender, String location, String nationality, String education, String profession, String language, String koreanLevel, String religion, String family, String hobbies, String goal, String lifestyle, boolean interest, String pic) {
        AppUser u = new AppUser(); u.setName(name); u.setEmail(email); u.setPassword(password); u.setAge(age); u.setGender(gender); u.setLocation(location); u.setNationality(nationality); u.setEducation(education); u.setProfession(profession); u.setLanguage(language); u.setKoreanLevel(koreanLevel); u.setReligion(religion); u.setFamilyBackground(family); u.setHobbies(hobbies); u.setMarriageGoal(goal); u.setLifestyle(lifestyle); u.setKoreanCultureInterest(interest); u.setProfilePic(pic); return u;
    }
}
