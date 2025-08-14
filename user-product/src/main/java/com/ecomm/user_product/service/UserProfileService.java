package com.ecomm.user_product.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomm.user_product.model.UserEcom;
import com.ecomm.user_product.repository.UpdateProfile;

@Service
public class UserProfileService {

    @Autowired
    private UpdateProfile profile;

    public void addProfile(UserEcom user) {
        try {
            profile.save(user);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public UserEcom getProfile(int userid) {
        return profile.findByUserId(userid);
    }

    public void updateProfile(UserEcom profileUser) {
        Optional<UserEcom> existingUserOpt = profile.findById((int)profileUser.getUserId());

        if (existingUserOpt.isPresent()) {
            UserEcom existingUser = existingUserOpt.get();

            // Update fields
            existingUser.setShopname(profileUser.getShopname());;
            existingUser.setPhoneNumber(profileUser.getPhoneNumber());
            existingUser.setAddress(profileUser.getAddress());
            // Add more fields as necessary

            profile.save(existingUser);
        } else {
            throw new RuntimeException("User not found with ID: " + profileUser.getUserId());
        }
    }





}
