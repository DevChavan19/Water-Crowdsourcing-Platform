package com.watercrowdsourcing.ums_service.dtos;

import java.time.LocalDate;

import com.watercrowdsourcing.ums_service.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserDTO {
	private Long userId;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	private String role; // Changed from Role enum to String for easier frontend consumption

	public UserDTO(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

}
