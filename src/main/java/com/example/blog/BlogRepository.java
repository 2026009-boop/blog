package com.example.blog;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class BlogRepository {
    private final JdbcClient jdbcClient;

    public BlogRepository(JdbcClient jdbcClient){
        this.jdbcClient = jdbcClient;
    }

    public List<Blog> findAll(){
        return jdbcClient.sql("select id, title, body, name from blogs").query(Blog.class).list();
    }

    public void save(Blog blog){
        jdbcClient.sql("insert into blogs (title, body, name) values (:title, :body, :name)")
                .param("title", blog.getTitle())
                .param("body", blog.getBody())
                .param("name", blog.getName()) 
                .update(); 
    }

    public Optional<Blog> findById(Long id){
        return jdbcClient.sql("select id, title, body, name from blogs where id = :id")
                    .param("id", id)
                    .query(Blog.class)
                    .optional();
    }
}
