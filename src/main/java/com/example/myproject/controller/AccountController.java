package com.example.myproject.controller;

import com.example.myproject.service.AccountService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.myproject.dto.AccountDTO;

@Controller
@RequestMapping("/account")
public class AccountController {
    
    private final AccountService accountService;

    AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // 회원가입 폼
    @GetMapping("/register")
    public void registerForm(){}

    // 회원가입 처리
    @PostMapping("/register")
    public String regiter(@ModelAttribute AccountDTO accountDTO){
        accountService.register(accountDTO);

        return "redirect:/auth/login";
    }
}
