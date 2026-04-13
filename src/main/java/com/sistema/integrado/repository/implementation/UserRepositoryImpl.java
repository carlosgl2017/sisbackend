package com.sistema.integrado.repository.implementation;

import com.sistema.integrado.domain.Role;
import com.sistema.integrado.domain.User;
import com.sistema.integrado.exception.ApiException;
import com.sistema.integrado.repository.RoleRepository;
import com.sistema.integrado.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import static com.sistema.integrado.enumeration.RoleType.ROLE_USER;
import static com.sistema.integrado.query.UserQuery.*;
import static java.util.Objects.requireNonNull;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
@Slf4j

public class UserRepositoryImpl implements UserRepository<User> {
    public final NamedParameterJdbcTemplate jdbc;
    private final RoleRepository<Role> roleRepository;

    @Override
    public User create(User user) {
        //Check the email is unique
        if(getEmailCount(user.getEmail().trim().toLowerCase())>0) throw new ApiException("El correo esta en uso, Por favor intente con otro correo.");
        //save new user
        try {
            KeyHolder holder=new GeneratedKeyHolder();
            SqlParameterSource parameters = getSqlParameterSource(user);
            jdbc.update(INSERT_USER_QUERY,parameters,holder);
            user.setId(requireNonNull(holder.getKey()).longValue());
            //Add role to the user
            roleRepository.addRoleToUser(user.getId(),ROLE_USER.name());
            //Send verification URL
            //Save URL In verification table
            //Send email to user with verification URL
            //Return  the newly created user
            //If any errors, throw exception with proper message
        }catch (EmptyResultDataAccessException exception)
        {
        }catch (Exception exception){}


        return null;
    }

    @Override
    public Collection<User> list(int page, int pageSize) {
        return List.of();
    }

    @Override
    public User get(Long id) {
        return null;
    }

    @Override
    public User update(User data) {
        return null;
    }

    @Override
    public Boolean delete(Long id) {
        return null;
    }
    private Integer getEmailCount(String email) {
        return jdbc.queryForObject(COUNT_USER_EMAIL_QUERY, Map.of("email", email), Integer.class);
    }

    private SqlParameterSource getSqlParameterSource(User user) {
        return new MapSqlParameterSource()
                .addValue("firstName", user.getFirstName())
                .addValue("lastName", user.getLastName())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword());
    }
}
