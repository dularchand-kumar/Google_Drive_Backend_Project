package com.dular.Drive_Backend_Project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dular.Drive_Backend_Project.entity.FileEntity;

@Repository
public interface FileRepository extends JpaRepository<FileEntity,Long> {
}
