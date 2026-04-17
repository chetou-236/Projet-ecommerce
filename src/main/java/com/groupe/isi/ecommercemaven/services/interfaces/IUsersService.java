package com.groupe.isi.ecommercemaven.services.interfaces;

import com.groupe.isi.ecommercemaven.dto.UsersDto;

import java.util.List;

public interface IUsersService {
    UsersDto login(String email, String password);

    boolean register(UsersDto usersDto);

    UsersDto getUsers();

    List<UsersDto> getAllUsers();

    UsersDto findUsersById(Long userId);
}
