package com.groupe.isi.ecommercemaven.dao;

import java.util.List;

public interface IRepository<T> {

    boolean create(T entity);

    boolean update(T entity);

    boolean deleteById(Object id);

    T findById(Object id);

    List<T> findAll();

}
