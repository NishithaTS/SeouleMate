package com.seoulmate.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String name;
    @Email @Column(unique = true) private String email;
    @NotBlank private String password;

    @Min(18) @Max(80) private int age;
    private String gender;
    private String location;
    private String nationality;
    private String education;
    private String profession;
    private String language;
    private String koreanLevel;
    private String religion;
    @Column(length = 800) private String familyBackground;
    @Column(length = 800) private String hobbies;
    private String marriageGoal;
    private String lifestyle;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean koreanCultureInterest = false;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean verified = false;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean emailVerified = false;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean phoneVerified = false;
    private String phoneNumber;
    private String verificationCode;
    private String pendingVerificationMethod;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean familyApproved = false;
    private String profilePic;
    @Enumerated(EnumType.STRING) private UserRole role = UserRole.USER;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getKoreanLevel() { return koreanLevel; }
    public void setKoreanLevel(String koreanLevel) { this.koreanLevel = koreanLevel; }
    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }
    public String getFamilyBackground() { return familyBackground; }
    public void setFamilyBackground(String familyBackground) { this.familyBackground = familyBackground; }
    public String getHobbies() { return hobbies; }
    public void setHobbies(String hobbies) { this.hobbies = hobbies; }
    public String getMarriageGoal() { return marriageGoal; }
    public void setMarriageGoal(String marriageGoal) { this.marriageGoal = marriageGoal; }
    public String getLifestyle() { return lifestyle; }
    public void setLifestyle(String lifestyle) { this.lifestyle = lifestyle; }
    public boolean isKoreanCultureInterest() { return koreanCultureInterest; }
    public void setKoreanCultureInterest(boolean koreanCultureInterest) { this.koreanCultureInterest = koreanCultureInterest; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public boolean isEmailVerified() { return emailVerified; }
    public void setEmailVerified(boolean emailVerified) { this.emailVerified = emailVerified; }
    public boolean isPhoneVerified() { return phoneVerified; }
    public void setPhoneVerified(boolean phoneVerified) { this.phoneVerified = phoneVerified; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getVerificationCode() { return verificationCode; }
    public void setVerificationCode(String verificationCode) { this.verificationCode = verificationCode; }
    public String getPendingVerificationMethod() { return pendingVerificationMethod; }
    public void setPendingVerificationMethod(String pendingVerificationMethod) { this.pendingVerificationMethod = pendingVerificationMethod; }
    public boolean isFamilyApproved() { return familyApproved; }
    public void setFamilyApproved(boolean familyApproved) { this.familyApproved = familyApproved; }
    public String getProfilePic() { return profilePic; }
    public void setProfilePic(String profilePic) { this.profilePic = profilePic; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}
