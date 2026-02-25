package br.com.nogueiranogueira.aularefatoracao.solidproject.repository;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Implementação de operações customizadas de usuários.
 * Encapsula lógica específica de negócio sobre usuários.
 */
@Repository
public class GerenciadorUsuarioRepositoryImpl implements GerenciadorUsuarioRepository {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public List<Usuario> buscarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public void excluir(Usuario usuario) {
        usuarioRepository.delete(usuario);
    }

    @Override
    public List<Usuario> buscarPorFiltroAvancados(String nome, String email, String tipoUsuario) {
        throw new UnsupportedOperationException("Busca avançada com filtros ainda não foi implementada. Este método será desenvolvido em uma próxima versão.");
    }

    @Override
    public long contarUsuariosPorTipo(String tipoUsuario) {
        return usuarioRepository.findAll().stream()
                .filter(u -> u.getTipo().equals(tipoUsuario))
                .count();
    }

    @Override
    public List<Object[]> gerarRelatorioUsuariosPorTipo() {
        throw new UnsupportedOperationException("Geração de relatório de usuários por tipo ainda não foi implementada. Este método será desenvolvido em uma próxima versão.");
    }
}

