package com.taskflow.service;

import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.model.Project;
import com.taskflow.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository repository;
    public ProjectService(ProjectRepository repository){
        this.repository = repository;
    }
    public List<Project> listar(){
        return repository.findAll();
    }
    public Project buscarPorId(Long id){
        return repository.findById(id).orElseThrow(()->new ProjectNotFoundException(id));
    }
    public Project salvar(Project project){
        return repository.save(project);
    }
    public void deletar(Long id){
        if(!repository.existsById(id)){
            throw new ProjectNotFoundException(id);
        }
        repository.deleteById(id);
    }
    public Project editarProjeto(Long id, Project dados){
        Project project = buscarPorId(id);
        project.setName(dados.getName());
        project.setDescription(dados.getDescription());
        return repository.save(project);
    }
}
