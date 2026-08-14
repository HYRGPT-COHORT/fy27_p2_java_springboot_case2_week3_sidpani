package com.deloitte.entity;

import com.deloitte.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen")
	@TableGenerator(name = "user_gen", table = "user_id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", pkColumnValue = "user_id", initialValue = 202600, allocationSize = 1)
	private long userId;
	
	// Diagram stores role as TINYINT. Using an enum + ORDINAL persists it as a
	// small integer (0, 1, ...) while keeping the code type-safe.
	@Enumerated(EnumType.ORDINAL)
	@Column(name = "user_role", nullable = false, columnDefinition = "TINYINT")
	private Role role;
	@Column(name = "user_email", nullable = false, length = 50, unique = true)
	private String userEmail;
	@Column(name = "user_name", nullable = false, length = 50)
	private String userName;
	@Column(name = "user_password", nullable = false, length = 50)
	private String userPassword;
	@Column(name = "user_profile", length = 255)
	private String userProfile;

}
