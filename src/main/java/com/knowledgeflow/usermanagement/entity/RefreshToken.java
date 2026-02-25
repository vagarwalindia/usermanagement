package com.knowledgeflow.usermanagement.entity;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
@Table(name = "refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
public class RefreshToken implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -468416835358355647L;
	@Id
	@Column(updatable = false, nullable = false)
	private UUID id;
	private UUID userId;
	private String tokenHash;
	@Column(nullable = false)
	private Boolean revoked = false;
	@CreationTimestamp
	@Column(updatable = false, nullable = false)
	private Instant issuedAt;
	@Column(nullable = false)
	private Instant expiresAt;
	@Column(nullable = false)
	@UpdateTimestamp
	private Instant lastUsed;
	private String deviceInfo;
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
