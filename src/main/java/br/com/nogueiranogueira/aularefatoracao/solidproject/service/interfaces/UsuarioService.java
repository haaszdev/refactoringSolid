package br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

@SuppressWarnings("all")
public interface UsuarioService {
    Usuario criarUsuario(UsuarioDTO dto);
    void validarEmail(String email);
    void validarIdade(int idade);
}

