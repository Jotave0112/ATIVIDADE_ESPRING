package com.estudos.estudos_spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.estudos.estudos_spring.model.Curso;
import com.estudos.estudos_spring.repository.CursoRepository;


@CrossOrigin
@RestController
@RequestMapping("/cursos")
public class CursoController {
    

@Autowired
private CursoRepository cursoRepository;

@PostMapping
public ResponseEntity<String> save(@RequestBody Curso curso) {
    cursoRepository.save(curso);
    return ResponseEntity.ok("Curso salvo!");
}

@GetMapping("/{id}")
public ResponseEntity<Curso> findById(@PathVariable Integer id){
    return ResponseEntity.ok(cursoRepository.findById(id));
 }

@PutMapping("/{id}")
public ResponseEntity<String> update(@PathVariable Integer id, @RequestBody Curso curso) {
    curso.setId(id);
    cursoRepository.update(curso);
    return ResponseEntity.ok("Curso atualizado!");
}
@DeleteMapping("/{id}")
public ResponseEntity<String> delete(@PathVariable Integer id) {
    cursoRepository.delete(id);
    return ResponseEntity.ok("Curso deletado!");    
}
}
