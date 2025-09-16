package com.example.demo.Repository;

import com.example.demo.Model.AlunoModel;
import com.example.demo.Service.AlunoService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository <AlunoModel, Long> {
}
