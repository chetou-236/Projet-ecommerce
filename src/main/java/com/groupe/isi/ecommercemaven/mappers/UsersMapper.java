package com.groupe.isi.ecommercemaven.mappers;

import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.entities.Users;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UsersMapper {
    public UsersDto toUsersDto(Users users) {
      UsersDto usersDto = new UsersDto();
      usersDto.setId(users.getId());
      usersDto.setEmail(users.getEmail());
      usersDto.setPassword(users.getPassword());
      return usersDto;
    }
    public Users toUsersEntity(UsersDto usersDto) {
        Users users = new Users();
        users.setEmail(usersDto.getEmail());
        users.setPassword(usersDto.getPassword());
        return users;
    }

    public List<UsersDto> toUsersDto(List<Users> usersList) {
        List<UsersDto> usersDtoList = new ArrayList<>();
        for (Users users : usersList) {
            usersDtoList.add(toUsersDto(users));
        }
        return usersDtoList;
    }
    public List<Users> toUsersEntity(List<UsersDto> usersDtoList) {
        List<Users> usersEntityList = new ArrayList<>();
        for (UsersDto usersDto : usersDtoList) {
            usersEntityList.add(toUsersEntity(usersDto));
        }
        return usersEntityList;
    }
}
