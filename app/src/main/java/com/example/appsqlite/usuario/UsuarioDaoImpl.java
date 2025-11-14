package com.example.appsqlite.usuario;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.appsqlite.database.AppDatabaseHelper;
import com.example.appsqlite.database.BaseDao;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDaoImpl implements BaseDao<Usuario> {
    private SQLiteDatabase db;
    public UsuarioDaoImpl(Context context) {
        AppDatabaseHelper helper = new AppDatabaseHelper(context);
        this.db = helper.getWritableDatabase();
    }
    public Long inserir(Usuario usuario) {
        ContentValues values = new ContentValues();
        values.put("nome", usuario.getNome());
        values.put("email", usuario.getEmail());
        return db.insert("usuario", null, values);
    }
    public List<Usuario> buscarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM usuario", null);

        while (c.moveToNext()) {
            Usuario u = new Usuario();
            u.setId(c.getInt(c.getColumnIndexOrThrow("id")));
            u.setNome(c.getString(c.getColumnIndexOrThrow("nome")));
            u.setEmail(c.getString(c.getColumnIndexOrThrow("email")));
            usuarios.add(u);
        }
        c.close();
        return usuarios;
    }
    public Usuario buscarUm(Integer id) {
        Usuario usuario = null;
        Cursor c = db.rawQuery("SELECT * FROM usuario WHERE id = ?",
                new String[]{String.valueOf(id)});

        if (c.moveToFirst()) {
            usuario = new Usuario();
            usuario.setId(c.getInt(c.getColumnIndexOrThrow("id")));
            usuario.setNome(c.getString(c.getColumnIndexOrThrow("nome")));
            usuario.setEmail(c.getString(c.getColumnIndexOrThrow("email")));
        }
        c.close();
        return usuario;
    }
    public Integer atualizar(Usuario usuario) {
        ContentValues values = new ContentValues();
        values.put("nome", usuario.getNome());
        values.put("email", usuario.getEmail());
        return db.update("usuario", values, "id=?", new String[]{String.valueOf(usuario.getId())});
    }
    public Integer deletar(Integer id) {
        return db.delete("usuario", "id=?", new String[]{String.valueOf(id)});
    }
}
