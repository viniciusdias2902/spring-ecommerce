package tech.viniciusdias.ecommerce.controller.dto;

public record CreateUserDto(String fullName, String street, int number, String additionalAddressInformation) {
}
