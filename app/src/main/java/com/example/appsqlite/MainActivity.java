package com.example.appsqlite;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.appsqlite.usuario.Usuario;
import com.example.appsqlite.usuario.UsuarioService;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        try {
            UsuarioService usuarioService = new UsuarioService(this);
            Usuario u = new Usuario();
            u.setNome("Teste");
            u.setEmail("teste@email.com");
            usuarioService.cadastrarUsuario(u);
        } catch (Exception e) {
            Log.e("ERRO", e.getMessage());
        }

    }
}