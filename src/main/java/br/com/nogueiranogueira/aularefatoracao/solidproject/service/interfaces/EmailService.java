package br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces;

@SuppressWarnings("all")
public interface EmailService {
    void sendEmail(String to, String subject, String body);
}

