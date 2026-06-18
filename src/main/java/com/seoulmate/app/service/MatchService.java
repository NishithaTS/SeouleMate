package com.seoulmate.app.service;

import com.seoulmate.app.model.AppUser;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MatchService {
    public int score(AppUser a, AppUser b) {
        int score = 0;
        int ageDiff = Math.abs(a.getAge() - b.getAge());
        if (ageDiff <= 2) score += 18;
        else if (ageDiff <= 5) score += 10;
        if (same(a.getLocation(), b.getLocation())) score += 15;
        if (same(a.getEducation(), b.getEducation())) score += 10;
        if (same(a.getProfession(), b.getProfession())) score += 8;
        if (same(a.getLanguage(), b.getLanguage())) score += 10;
        if (same(a.getReligion(), b.getReligion())) score += 8;
        if (same(a.getMarriageGoal(), b.getMarriageGoal())) score += 18;
        if (same(a.getLifestyle(), b.getLifestyle())) score += 12;
        if (a.isKoreanCultureInterest() == b.isKoreanCultureInterest()) score += 10;
        if (same(a.getKoreanLevel(), b.getKoreanLevel())) score += 6;
        if (a.isEmailVerified() && b.isEmailVerified()) score += 8;
        if (a.isPhoneVerified() && b.isPhoneVerified()) score += 8;
        if (a.isFamilyApproved() && b.isFamilyApproved()) score += 6;
        if (same(a.getLocation(), b.getLocation()) && same(a.getMarriageGoal(), b.getMarriageGoal()) && a.isEmailVerified() && b.isEmailVerified()) score += 8;
        return Math.min(score, 100);
    }

    private boolean same(String a, String b) {
        return a != null && b != null && a.trim().equalsIgnoreCase(b.trim());
    }

    public List<AppUser> rankedMatches(AppUser current, List<AppUser> others) {
        others.sort((u1, u2) -> Integer.compare(score(current, u2), score(current, u1)));
        return others;
    }
}
