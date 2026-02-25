package com.knowledgeflow.usermanagement.base.entity;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Data;

@MappedSuperclass
@Data
public abstract class BaseEntity implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -459820339772289538L;
	@Id
	@Column(updatable = false, nullable = false)
	private UUID id;
	@CreationTimestamp
	@Column(updatable = false, nullable = false)
	private Instant createdAt;
	@UpdateTimestamp
	@Column(nullable = false)
	private Instant updatedAt;
	@Column(nullable = false)
	private Boolean isActive = true;
	
	@PrePersist
	public void generateId() {
		if(id == null) {
			id = UUID.randomUUID();
		}
	}
	
	public Instant getCreatedAt() {
		return createdAt;
	}
	public Instant getUpatedAt() {
		return updatedAt;
	}
	public UUID getId() {
		return id;
	}
	
	
	

}
