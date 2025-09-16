package com.example.demo.Service;

import com.example.demo.Model.AlunoModel;
import com.example.demo.Repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunorepository;

    public AlunoModel CadastroAluno(AlunoModel aluno){
        return alunorepository.save(aluno);
    }

    public List<AlunoModel> ListadeALuno(){
        return alunorepository.findAll();
    }

    public Optional<AlunoModel> AlunobyID(Long id){
        return alunorepository.findById(id);
    }
}
