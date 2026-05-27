package com.test.post_test.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {

	@NotBlank(message = "Name must not be blank")
	private String name;

	@Min(value = 18, message = "Age must be 18 or above")
	private int age;
}
