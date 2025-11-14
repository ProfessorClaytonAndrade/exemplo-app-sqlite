package com.example.appsqlite.usuario;

import android.content.Context;

import java.util.List;

public class UsuarioService {
    private UsuarioDaoImpl usuarioDao;

    public UsuarioService(Context context) {
        usuarioDao = new UsuarioDaoImpl(context);
    }

    public long cadastrarUsuario(Usuario usuario) throws Exception {
        if (usuario.getNome() == null || usuario.getNome().isEmpty()) {
            throw new Exception("Nome é obrigatório");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isEmpty()) {
            throw new Exception("Email é obrigatório");
        }
        return usuarioDao.inserir(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDao.buscarTodos();
    }
    public Usuario buscarUsuario(Integer id) {
        return usuarioDao.buscarUm(id);
    }

    public void atualizarUsuario(Usuario usuario) throws Exception {
        if (usuario.getId() <= 0) {
            throw new Exception("Usuário inválido");
        }
        usuarioDao.atualizar(usuario);
    }

    public void excluirUsuario(int id) {
        usuarioDao.deletar(id);
    }
}
