package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces.UsuarioMailSenderServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioMailSenderServiceImpl implements UsuarioMailSenderServiceInterface {

    @Autowired
    private SmtpEmailService smtpEmailService;

    @Override
    public void enviarEmailBoasVindas(String email) {
        String assunto = "Bem-vindo ao nosso sistema!";
        String mensagem = "Olá! Obrigado por se cadastrar em nosso sistema. "
                + "Você agora tem acesso a todos os recursos disponíveis.";


        smtpEmailService.sendEmail(email, assunto, mensagem);
    }
}

