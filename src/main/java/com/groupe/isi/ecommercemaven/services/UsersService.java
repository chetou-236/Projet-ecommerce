package com.groupe.isi.ecommercemaven.services;

import com.groupe.isi.ecommercemaven.dao.IUsersRepository;
import com.groupe.isi.ecommercemaven.dao.UsersRepository;
import com.groupe.isi.ecommercemaven.dto.UsersDto;
import com.groupe.isi.ecommercemaven.entities.Users;
import com.groupe.isi.ecommercemaven.mappers.UsersMapper;
import com.groupe.isi.ecommercemaven.services.interfaces.IUsersService;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class UsersService implements IUsersService {
    private final IUsersRepository usersRepository = new UsersRepository();
    private final UsersMapper usersMapper = new UsersMapper();

    @Override
    public UsersDto login(String email, String password) {
        Users user = usersRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return usersMapper.toUsersDto(user);
        }

        return null;
    }

    @Override
    public boolean register(UsersDto usersDto) {
        if(usersDto == null || usersDto.getEmail() == null || usersDto.getPassword() == null){
            return false;
        }
        Users user = usersMapper.toUsersEntity(usersDto);
        return usersRepository.create(user);
    }

    @Override
    public UsersDto getUsers() {
        Users user = usersRepository.findById(1);
        if (user != null) {
            return usersMapper.toUsersDto(user);
        }
        return null;
    }

    @Override
    public List<UsersDto> getAllUsers() {
        List<Users> usersList = usersRepository.findAll();
        return usersMapper.toUsersDto(usersList);
    }

    @Override
    public UsersDto findUsersById(Long userId) {
        Users user = usersRepository.findById(userId);
        if (user != null) {
            return usersMapper.toUsersDto(user);
        }
        return null;
    }
}
