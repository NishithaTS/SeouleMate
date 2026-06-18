package com.seoulmate.app.controller;

import com.seoulmate.app.model.*;
import com.seoulmate.app.repository.*;
import com.seoulmate.app.service.AuthService;
import com.seoulmate.app.service.MatchService;
import com.seoulmate.app.service.VerificationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.*;

@Controller
public class AppController {
    private final UserRepository userRepository;
    private final InterestRepository interestRepository;
    private final AuthService authService;
    private final MatchService matchService;
    private final VerificationService verificationService;
    @Value("${app.upload.dir}") private String uploadDir;

    public AppController(UserRepository userRepository, InterestRepository interestRepository, AuthService authService, MatchService matchService, VerificationService verificationService) {
        this.userRepository = userRepository; this.interestRepository = interestRepository; this.authService = authService; this.matchService = matchService; this.verificationService = verificationService;
    }

    private AppUser current(HttpSession session) {
        Object id = session.getAttribute("userId");
        if (id == null) return null;
        return userRepository.findById((Long) id).orElse(null);
    }

    @GetMapping("/") public String home(Model model, HttpSession session) { model.addAttribute("user", current(session)); return "home"; }
    @GetMapping("/register") public String registerForm(Model model) { model.addAttribute("user", new AppUser()); return "register"; }

    @PostMapping("/register") public String register(@ModelAttribute AppUser user, @RequestParam("photo") MultipartFile photo, HttpSession session, Model model) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) { model.addAttribute("error", "Email already exists"); return "register"; }
        handlePhoto(user, photo);
        AppUser saved = authService.register(user);
        session.setAttribute("userId", saved.getId());
        return "redirect:/dashboard";
    }

    @GetMapping("/login") public String loginForm() { return "login"; }
    @PostMapping("/login") public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        return authService.login(email, password).map(user -> { session.setAttribute("userId", user.getId()); return "redirect:/dashboard"; })
                .orElseGet(() -> { model.addAttribute("error", "Invalid email or password"); return "login"; });
    }
    @GetMapping("/logout") public String logout(HttpSession session) { session.invalidate(); return "redirect:/"; }

    @GetMapping("/dashboard") public String dashboard(Model model, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        List<AppUser> matches = userRepository.findByGenderNotIgnoreCase(user.getGender());
        matches.removeIf(u -> u.getId().equals(user.getId()));
        model.addAttribute("user", user); model.addAttribute("matches", matchService.rankedMatches(user, matches)); model.addAttribute("matchService", matchService);
        return "dashboard";
    }

    @GetMapping("/profile/{id}") public String profile(@PathVariable Long id, Model model, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        AppUser profile = userRepository.findById(id).orElseThrow();
        model.addAttribute("user", user); model.addAttribute("profile", profile); model.addAttribute("score", matchService.score(user, profile));
        return "profile";
    }

    @GetMapping("/edit") public String edit(Model model, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        model.addAttribute("user", user); return "edit";
    }

    @PostMapping("/edit") public String saveEdit(@ModelAttribute AppUser form, @RequestParam("photo") MultipartFile photo, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        user.setName(form.getName()); user.setAge(form.getAge()); user.setGender(form.getGender()); user.setLocation(form.getLocation()); user.setNationality(form.getNationality()); user.setEducation(form.getEducation()); user.setProfession(form.getProfession()); user.setLanguage(form.getLanguage()); user.setKoreanLevel(form.getKoreanLevel()); user.setReligion(form.getReligion()); user.setFamilyBackground(form.getFamilyBackground()); user.setHobbies(form.getHobbies()); user.setMarriageGoal(form.getMarriageGoal()); user.setLifestyle(form.getLifestyle()); user.setKoreanCultureInterest(form.isKoreanCultureInterest());
        if (!Objects.equals(user.getPhoneNumber(), form.getPhoneNumber())) {
            user.setPhoneVerified(false);
            user.setVerificationCode(null);
            user.setPendingVerificationMethod(null);
        }
        user.setPhoneNumber(form.getPhoneNumber());
        handlePhoto(user, photo);
        userRepository.save(user);
        return "redirect:/dashboard";
    }

    @GetMapping("/verify") public String verifyPage(Model model, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        return "verify";
    }

    @PostMapping("/verify/send") public String sendVerification(@RequestParam String method, HttpSession session, Model model) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        String normalized = method.trim().toUpperCase();
        if ("PHONE".equalsIgnoreCase(normalized) && (user.getPhoneNumber() == null || user.getPhoneNumber().isBlank())) {
            model.addAttribute("user", user);
            model.addAttribute("error", "Please add a phone number in your profile before requesting phone verification.");
            return "verify";
        }
        String code = String.format("%06d", new Random().nextInt(900000) + 100000);
        user.setVerificationCode(code);
        user.setPendingVerificationMethod(normalized);
        userRepository.save(user);
        try {
            verificationService.sendVerification(user, normalized, code);
            model.addAttribute("message", "Verification code sent to your " + normalized.toLowerCase() + ". Enter it below to complete verification.");
        } catch (Exception e) {
            model.addAttribute("error", "Unable to send verification code: " + e.getMessage());
        }
        model.addAttribute("user", user);
        return "verify";
    }

    @PostMapping("/verify") public String verifyCode(@RequestParam String code, HttpSession session, Model model) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        model.addAttribute("user", user);
        if (user.getVerificationCode() == null || !user.getVerificationCode().equals(code.trim())) {
            model.addAttribute("error", "Invalid code. Please try again.");
            return "verify";
        }
        String method = user.getPendingVerificationMethod();
        if ("PHONE".equalsIgnoreCase(method)) {
            user.setPhoneVerified(true);
            user.setVerified(true);
            model.addAttribute("success", "Phone number verified successfully. Your account is now verified.");
        } else if ("EMAIL".equalsIgnoreCase(method)) {
            user.setEmailVerified(true);
            user.setVerified(true);
            model.addAttribute("success", "Email verified successfully. Your account is now verified.");
        } else {
            model.addAttribute("error", "Unknown verification method.");
            return "verify";
        }
        user.setVerificationCode(null);
        user.setPendingVerificationMethod(null);
        userRepository.save(user);
        return "verify";
    }

    @PostMapping("/interest/{id}") public String interest(@PathVariable Long id, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        if (interestRepository.findBySenderIdAndReceiverId(user.getId(), id).isEmpty()) {
            Interest interest = new Interest(); interest.setSenderId(user.getId()); interest.setReceiverId(id); interest.setStatus("PENDING"); interestRepository.save(interest);
        }
        return "redirect:/profile/" + id;
    }

    @GetMapping("/interests") public String interests(Model model, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        List<Interest> incoming = interestRepository.findByReceiverId(user.getId());
        Map<Long, AppUser> users = new HashMap<>();
        for (Interest i : incoming) userRepository.findById(i.getSenderId()).ifPresent(u -> users.put(i.getSenderId(), u));
        model.addAttribute("user", user); model.addAttribute("incoming", incoming); model.addAttribute("users", users); return "interests";
    }
    @PostMapping("/interests/{id}/{status}") public String updateInterest(@PathVariable Long id, @PathVariable String status, HttpSession session) {
        AppUser user = current(session); if (user == null) return "redirect:/login";
        Interest interest = interestRepository.findById(id).orElseThrow();
        if (interest.getReceiverId().equals(user.getId())) { interest.setStatus(status.toUpperCase()); interestRepository.save(interest); }
        return "redirect:/interests";
    }

    @GetMapping("/admin") public String admin(Model model, HttpSession session) {
        AppUser user = current(session); if (user == null || user.getRole() != UserRole.ADMIN) return "redirect:/login";
        model.addAttribute("user", user); model.addAttribute("users", userRepository.findAll()); return "admin";
    }
    @PostMapping("/admin/verify/{id}") public String verify(@PathVariable Long id, HttpSession session) { AppUser user = current(session); if (user == null || user.getRole() != UserRole.ADMIN) return "redirect:/login"; AppUser u = userRepository.findById(id).orElseThrow(); u.setVerified(!u.isVerified()); userRepository.save(u); return "redirect:/admin"; }
    @PostMapping("/admin/family/{id}") public String family(@PathVariable Long id, HttpSession session) { AppUser user = current(session); if (user == null || user.getRole() != UserRole.ADMIN) return "redirect:/login"; AppUser u = userRepository.findById(id).orElseThrow(); u.setFamilyApproved(!u.isFamilyApproved()); userRepository.save(u); return "redirect:/admin"; }
    @PostMapping("/admin/delete/{id}") public String delete(@PathVariable Long id, HttpSession session) { AppUser user = current(session); if (user == null || user.getRole() != UserRole.ADMIN) return "redirect:/login"; userRepository.deleteById(id); return "redirect:/admin"; }

    private void handlePhoto(AppUser user, MultipartFile photo) {
        try {
            if (photo != null && !photo.isEmpty()) {
                Files.createDirectories(Path.of(uploadDir));
                String safeName = UUID.randomUUID() + "-" + photo.getOriginalFilename().replaceAll("[^a-zA-Z0-9._-]", "_");
                Path path = Path.of(uploadDir, safeName);
                Files.copy(photo.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                user.setProfilePic("/uploads/" + safeName);
            } else if (user.getProfilePic() == null || user.getProfilePic().isBlank()) {
                user.setProfilePic("/css/avatar1.svg");
            }
        } catch (Exception e) { throw new RuntimeException("Photo upload failed", e); }
    }
}
