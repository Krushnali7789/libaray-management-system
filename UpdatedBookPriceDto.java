package edu.library_management_system.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdatedBookPriceDto {
	@Min(value = 1, message = "Price must be greater than 0")
	private Double price;

}
