package com.projects.lovable_clone.service;

import com.projects.lovable_clone.dto.project.ProjectRequest;
import com.projects.lovable_clone.dto.project.ProjectResponse;
import com.projects.lovable_clone.dto.project.ProjectSummaryRespose;

import java.util.List;


public interface ProjectService {
    List<ProjectSummaryRespose> getUserProjects();

    ProjectSummaryRespose getUserProjectById(Long id);

     ProjectResponse updateProject(Long id, ProjectRequest request);

     ProjectResponse createProject(ProjectRequest request);

    void softDelete(Long id);

}
