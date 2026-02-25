package com.knowledgeflow.usermanagement.entity;

import com.knowledgeflow.usermanagement.base.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "flow_forge_user_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
public class FlowForgeUserType extends BaseEntity{
	/**
	 * 
	 */
	private static final long serialVersionUID = -62313643499966492L;
	@Column(nullable = false)
	private String name;
}
