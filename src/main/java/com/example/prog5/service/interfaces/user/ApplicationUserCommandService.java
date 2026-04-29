package com.example.prog5.service.interfaces.user;

import com.example.prog5.controller.viewmodel.RegisterViewModel;

public interface ApplicationUserCommandService {
    void registerUser(RegisterViewModel registerViewModel);
    boolean emailExists(String email);
}