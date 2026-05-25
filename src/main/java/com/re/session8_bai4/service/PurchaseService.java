package com.re.session8_bai4.service;

import org.springframework.stereotype.Service;

@Service
public class PurchaseService {
    public boolean checkUserPurchasedCourse(String username, Long courseId) {
        return "vip_user".equalsIgnoreCase(username);
    }
}