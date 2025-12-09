package com.example.tp1.dao;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;

public interface crud <T,PK>{
    public void create(T obj) throws SQLException;
    public T update(T obj) throws SQLException;
    public T delete(PK id) throws SQLException;
    public T get(PK id) throws SQLException;
    public List<T> getAll() throws SQLException;
}
