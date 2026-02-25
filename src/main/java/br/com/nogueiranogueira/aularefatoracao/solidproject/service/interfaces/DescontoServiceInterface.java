package br.com.nogueiranogueira.aularefatoracao.solidproject.service.interfaces;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

import java.util.List;

@SuppressWarnings("all")
public interface DescontoServiceInterface {

    int calculaDescontoTotal(List<Usuario> usuarios);
}

