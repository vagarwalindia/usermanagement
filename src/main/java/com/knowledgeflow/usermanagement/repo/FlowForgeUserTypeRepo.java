package com.knowledgeflow.usermanagement.repo;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.knowledgeflow.usermanagement.entity.FlowForgeUserType;

@Repository
public interface FlowForgeUserTypeRepo extends JpaRepository<FlowForgeUserType, UUID>{

}
