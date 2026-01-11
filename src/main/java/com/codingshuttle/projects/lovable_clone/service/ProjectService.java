package com.codingshuttle.projects.lovable_clone.service;

import com.codingshuttle.projects.lovable_clone.dto.project.ProjectRequest;
import com.codingshuttle.projects.lovable_clone.dto.project.ProjectResponse;
import com.codingshuttle.projects.lovable_clone.dto.project.ProjectSummaryRespose;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProjectService {
    List<ProjectSummaryRespose> getUserProjects();

     ProjectResponse getUserProjectById(Long id);

     ProjectResponse updateProject(Long id, ProjectRequest request);

     ProjectResponse createProject(ProjectRequest request);

    void softDelete(Long id);

}
