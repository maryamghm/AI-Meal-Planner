package org.dci.aimealplanner.exceptions;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyTaken.class)
    public String handleEmailAlreadyTaken(EmailAlreadyTaken ex, Model model){

        model.addAttribute("errorMassage", ex.getMessage());
        return "errors/emailAlreadyTaken";
    }

    @ExceptionHandler(PasswordInvalid.class)
    public String handlePasswordInvalid(PasswordInvalid ex, Model model ){

        model.addAttribute("errorMassage", ex.getMessage());
        return "errors/passwordInvalid";

    }

    @ExceptionHandler(VerificationTokenInvalid.class)
    public String handleVerificationTokenInvalid(VerificationTokenInvalid ex, Model model ){

        model.addAttribute("errorMassage", ex.getMessage());
        return "errors/verificationTokenInvalid";

    }


}
