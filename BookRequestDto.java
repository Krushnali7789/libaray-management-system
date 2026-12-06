package edu.library_management_system.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequestDto {
	 @NotBlank(message="Title can not be blank")
	private String title;
	 
	 @NotBlank(message="author can not be blank")
	private String Author;
	 
	 @Min(value=1,message="price must be graeter than 0")
	private Double price;
	 
	private Integer year;
}
