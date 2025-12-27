package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moduleId;
    
    private String moduleName;
    private String description;
    private Integer duration;
    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
    
    public Module() {}
    
    public Long getModuleId() { return moduleId; }
    public void setModuleId(Long moduleId) { this.moduleId = moduleId; }
    
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}