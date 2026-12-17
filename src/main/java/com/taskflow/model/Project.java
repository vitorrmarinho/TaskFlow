package com.taskflow.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(nullable = false, length = 100)
   private String name;
   @Column(length = 500)
   private String description;

   private LocalDateTime createdAt;

   public Project(){

   }
   public Project(Long id, String name, String description){
       this.id = id;
       this.name = name;
       this.description = description;
   }
   public Long getId(){
       return id;
   }
   public String getName(){
       return name;
   }
   public void setName(String name){
       this.name = name;
   }
   public String getDescription() {
       return description;
   }
   public void setDescription(String description){
       this.description = description;
   }
   public LocalDateTime getCreatedAt(){
       return createdAt;
   }
    @PrePersist
    void aoCriar() {
        createdAt = LocalDateTime.now();
    }
}
