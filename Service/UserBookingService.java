package com.example.TaringTicket.Service;

import com.example.TaringTicket.Repository.UserRepository;
import com.example.TaringTicket.entities.User;

public class UserBookingService {
    private UserRepository repository;
    public UserBookingService(User user){
        this.user=user;

    }
}
