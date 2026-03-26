package com.knowledgeflow.usermanagement.entity;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "user_permission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
public class UserPermission implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1344326668149228993L;
	@Id
	@Column(updatable = false, nullable = false)
	private UUID id;
	private String name;
	@CreationTimestamp
	@Column(updatable = false, nullable = false)
	private Instant createdAt;
	@Column(nullable = false)
	private Boolean isActive = true;
	@PrePersist
	public void generateId() {
		if(id == null) {
			id = UUID.randomUUID();
		}
	}
	public UUID getId() {
		return id;
	}

}
