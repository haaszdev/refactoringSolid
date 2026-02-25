package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioValidacaoServiceImpl validacaoService;

    @Autowired
    private UsuarioFactoryImpl usuarioFactory;

    @Autowired
    private UsuarioPersistenciaServiceImpl persistenciaService;

    @Override
    public Usuario criarUsuario(UsuarioDTO dto) {
        if (persistenciaService.emailExiste(dto.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado no sistema");
        }

        Usuario usuario = usuarioFactory.criar(dto);

        validacaoService.validarUsuario(usuario);

        return persistenciaService.salvar(usuario);
    }

    @Override
    public void validarEmail(String email) {
        Usuario usuarioTemp = new Usuario(null, email, null);
        validacaoService.validarUsuario(usuarioTemp);
    }

    @Override
    public void validarIdade(int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException("Usuário deve ser maior de idade");
        }
    }
}


