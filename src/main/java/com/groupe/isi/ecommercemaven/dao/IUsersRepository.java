package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.entities.Users;

public interface IUsersRepository extends IRepository<Users>{
    Users findByEmail(String email);
}
