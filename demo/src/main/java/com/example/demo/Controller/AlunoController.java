package com.example.demo.Controller;

import com.example.demo.Model.AlunoModel;
import com.example.demo.Service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/estudantes")
public class AlunoController {
    @Autowired
    private AlunoService alunoservice;

   @PostMapping("/novo")
    public AlunoModel Criaraluno(@RequestBody AlunoModel aluno){
       return alunoservice.CadastroAluno(aluno);
   }

   @GetMapping("/{Id}")
    public Optional<AlunoModel> findId(Long id){
       return alunoservice.AlunobyID(id);
   }

   @GetMapping("/lista")
    public List<AlunoModel> Listar(){
       return alunoservice.ListadeALuno();
   }
}
