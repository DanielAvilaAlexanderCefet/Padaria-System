package br.cefetrj.dao;

import br.cefetrj.model.Funcionario;

public class UsuarioDAO extends GenericDAO<Funcionario> {
    public UsuarioDAO()
    {
        super(Funcionario.class);
    }
}
