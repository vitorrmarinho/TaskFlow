package com.taskflow.controller;

import com.taskflow.model.Project;
import com.taskflow.service.ProjectService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service){
        this.service = service;
    }
    @GetMapping
    public List<Project> listar(){
        return service.listar();
    }
    @PostMapping
    public Project criar(@RequestBody Project project){
        return service.salvar(project);
    }
    @GetMapping("/{id}")
    public Project buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    @DeleteMapping("/{id}")
    public void deletarProjeto(@PathVariable Long id){
        service.deletar(id);
    }
    @PutMapping("/{id}")
    public Project editarProjeto(@PathVariable Long id, @RequestBody Project dados){
        return service.editarProjeto(id, dados);
    }

}

