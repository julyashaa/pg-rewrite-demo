package com.example.repository;

import com.example.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserBatchRepository {
    private final NamedParameterJdbcTemplate jdbc;

    public int insertBatch(List<User> users) {
        String sql = "INSERT INTO demo_users(name, age) VALUES (:name, :age)";

        MapSqlParameterSource[] batch = users.stream()
                .map(u -> new MapSqlParameterSource()
                        .addValue("name", u.getName())
                        .addValue("age", u.getAge()))
                .toArray(MapSqlParameterSource[]::new);

        return Arrays.stream(jdbc.batchUpdate(sql, batch)).sum();
    }
}
