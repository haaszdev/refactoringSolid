package br.com.nogueiranogueira.aularefatoracao.solidproject.repository;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

import java.util.List;
import java.util.Optional;
@SuppressWarnings("all")
public interface GerenciadorUsuarioRepository {

    Usuario salvar(Usuario usuario);

    Optional<Usuario> buscarPorId(Long id);

    List<Usuario> buscarTodos();

    void excluir(Usuario usuario);

    List<Usuario> buscarPorFiltroAvancados(String nome, String email, String tipoUsuario);

    long contarUsuariosPorTipo(String tipoUsuario);

    List<Object[]> gerarRelatorioUsuariosPorTipo();
}


