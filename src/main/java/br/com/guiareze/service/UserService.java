package br.com.guiareze.service;

import br.com.guiareze.entity.UserEntity;
import br.com.guiareze.exception.UserNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    @Transactional
    public UserEntity createUser(UserEntity userEntity) {
        UserEntity.persist(userEntity);
        return userEntity;
    }

    public List<UserEntity> findAll(Integer page, Integer size) {
        return UserEntity.findAll()
                .page(page, size)
                .list();
    }

    public UserEntity findById(UUID id) {
        return (UserEntity) UserEntity.findByIdOptional(id)
                .orElseThrow(UserNotFoundException::new);
    }

    @Transactional
    public UserEntity updateUser(UUID userId, UserEntity userEntity) {
        UserEntity userSaved = findById(userId);
        userSaved.username = userEntity.username;
        UserEntity.persist(userSaved);
        return userSaved;
    }

    @Transactional
    public void deleteById(UUID userId) {
        UserEntity userSaved = findById(userId);
        UserEntity.deleteById(userId);
    }
}
