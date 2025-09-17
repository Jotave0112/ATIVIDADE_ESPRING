package com.estudos.estudos_spring.repository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.estudos.estudos_spring.model.Curso;

@Repository
public class CursoRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Curso curso){
        return jdbcTemplate.update("INSERT CURSO (nome, descricao) VALUES (?, ?)",
            curso.getNome(),
            curso.getDescricao());
    }

    public int update(Curso curso){
        return jdbcTemplate.update("UPDATE CURSO SET nome = ?, descricao = ? WHERE id = ?",
            curso.getNome(),
            curso.getDescricao(),
            curso.getId());
    }

    public int delete(int id){
        return jdbcTemplate.update("DELETE FROM CURSO WHERE id = ?", id);
    }

    public Curso findById(Integer id) {
        return jdbcTemplate.queryForObject("SELECT * FROM curso WHERE id=?",
            new BeanPropertyRowMapper<>(Curso.class), id);
    }

    public List<Curso> findAll(){
        return jdbcTemplate.query("SELECT * FROM curso",
            new BeanPropertyRowMapper<>(Curso.class));
    }
}
