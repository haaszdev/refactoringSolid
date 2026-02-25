package br.com.nogueiranogueira.aularefatoracao.solidproject.controller;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.service.UsuarioMailSenderServiceImpl;
import br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller para gerenciar operações de usuários.
 * Responsável por receber requisições HTTP e orquestrar chamadas aos serviços.
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioMailSenderServiceImpl usuarioMailSenderService;

    /**
     * Cria um novo usuário.
     * @param usuarioDTO dados do usuário a criar
     * @return resposta com mensagem de sucesso ou erro
     */
    @PostMapping
    public ResponseEntity<String> criarUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        try {
            Usuario usuario = usuarioService.criarUsuario(usuarioDTO);
            usuarioMailSenderService.enviarEmailBoasVindas(usuario.getEmail());
            return ResponseEntity.ok("Usuário criado com sucesso");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro ao criar usuário");
        }
    }
}
