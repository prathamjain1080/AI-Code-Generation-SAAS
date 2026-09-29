package com.projects.lovable_clone.mapper;

import com.projects.lovable_clone.dto.project.ProjectResponse;
import com.projects.lovable_clone.dto.project.ProjectSummaryRespose;
import com.projects.lovable_clone.entity.Project;
import com.projects.lovable_clone.enums.ProjectRole;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryRespose toProjectSummaryResponse(Project project, ProjectRole role);

    List<ProjectSummaryRespose> toListOfProjectSummaryResponse(List<Project> projects);
}
