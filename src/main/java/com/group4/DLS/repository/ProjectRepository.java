package com.group4.DLS.repository;

import com.group4.DLS.domain.entity.Project;
import com.group4.DLS.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, String> {

    boolean existsByProjectNameAndCreatedBy(String projectName, User createdBy);

    List<Project> findAllByCreatedBy(User createdBy);
}
