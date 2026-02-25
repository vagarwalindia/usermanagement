package com.knowledgeflow.usermanagement.repo;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.knowledgeflow.usermanagement.entity.FlowForgeUser;

@Repository
public interface FlowForgeUserRepo extends JpaRepository<FlowForgeUser, UUID>, JpaSpecificationExecutor<FlowForgeUser>{
	
	@Query("""
		    SELECT u
		    FROM FlowForgeUser u
		    JOIN FETCH u.role
		    WHERE u.username = :username
		""")
		Optional<FlowForgeUser> findByUsername(String username);

	boolean findByEmailId(String emailId);
 
}
