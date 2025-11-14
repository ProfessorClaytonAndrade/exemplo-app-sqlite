package com.example.appsqlite.database;
import java.util.List;
public interface BaseDao<T> {
    public Long inserir(T t); // CREATE
    public List<T> buscarTodos(); // READ All
    public T buscarUm(Integer id); // READ ONE
    public Integer atualizar(T t); // UPDATE
    public Integer deletar(Integer id); // DELETE
}
