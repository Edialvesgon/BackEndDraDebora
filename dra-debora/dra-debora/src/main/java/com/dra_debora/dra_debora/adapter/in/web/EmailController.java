package com.dra_debora.dra_debora.adapter.in.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dra_debora.dra_debora.application.service.EmailService;
import com.dra_debora.dra_debora.domain.Email;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/email")
@CrossOrigin(origins = "http://localhost:5173")
public class EmailController {

    EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping()
    public ResponseEntity<String> postMethodName(@RequestBody Email email) {

        try {
            email.setAssunto("teste | teste");
            String email2 = emailService.enviarEmailTexto(email.getDestinatario(), email.getAssunto(),
                    email.getMensagem());

            return ResponseEntity.ok().body(email2);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

}
