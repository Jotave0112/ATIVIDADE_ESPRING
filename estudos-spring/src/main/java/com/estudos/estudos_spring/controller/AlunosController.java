package com.estudos.estudos_spring.controller;
import com.estudos.estudos_spring.Alunos;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/alunos")
public class AlunosController {

    private List<Alunos> listaAlunos = new ArrayList<>();
    private int proximoId = 1;

    @PostMapping
    public Alunos addAlunos(@RequestBody Alunos alunos) {
        alunos.setId(proximoId++);
        listaAlunos.add(alunos);
        return alunos;
    }

   
    @GetMapping
    public List<Alunos> listarTodos() {
        return listaAlunos;
    }


    @GetMapping("/{id}")
    public Alunos listarAlunosPorId(@PathVariable int id) {
        for (Alunos aluno : listaAlunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }


    @PutMapping("/{id}")
    public Alunos atualizarAlunos(@PathVariable int id, @RequestBody Alunos novos) {
        for (Alunos aluno : listaAlunos) {
            if (aluno.getId() == id) {
                aluno.setNome(novos.getNome());
                aluno.setCpf(novos.getCpf());
                aluno.setMatricula(novos.getMatricula());
                aluno.setEmail(novos.getEmail());
                aluno.setTelefone(novos.getTelefone());
                return aluno;
            }
        }
        return null;
    }


    @DeleteMapping("/{id}")
    public String deletarAlunos(@PathVariable int id) {
        for (Alunos aluno : listaAlunos) {
            if (aluno.getId() == id) {
                listaAlunos.remove(aluno);
                return "Aluno deletado com sucesso!";
            }
        }
        return "Aluno não encontrado.";
    }
}
