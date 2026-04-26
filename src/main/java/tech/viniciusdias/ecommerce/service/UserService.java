package tech.viniciusdias.ecommerce.service;

import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import tech.viniciusdias.ecommerce.controller.dto.CreateUserDto;
import tech.viniciusdias.ecommerce.entity.BillingAddressEntity;
import tech.viniciusdias.ecommerce.entity.UserEntity;
import tech.viniciusdias.ecommerce.repository.BillingAddressRepository;
import tech.viniciusdias.ecommerce.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BillingAddressRepository billingAddressRepository;

    public UserService(UserRepository userRepository, BillingAddressRepository billingAddressRepository) {
        this.userRepository = userRepository;
        this.billingAddressRepository = billingAddressRepository;
    }

    public UserEntity createUser(CreateUserDto dto) {
        BillingAddressEntity billingAddress = createBillingAddress(dto);
        billingAddressRepository.save(billingAddress);
        UserEntity user = createUser(dto, billingAddress);
        userRepository.save(user);
        return user;
    }

    private BillingAddressEntity createBillingAddress(CreateUserDto dto) {
        BillingAddressEntity billingAddress = new BillingAddressEntity();
        billingAddress.setStreet(dto.street());
        billingAddress.setNumber(dto.number());
        if (StringUtils.hasText(dto.additionalAddressInformation())) {
            billingAddress.setAdditionalAddressInformation(dto.additionalAddressInformation());
        }
        return billingAddress;
    }

    private UserEntity createUser(CreateUserDto dto, BillingAddressEntity billingAddress) {
        UserEntity user = new UserEntity();
        user.setFullName(dto.fullName());
        user.setBillingAddress(billingAddress);
        return user;
    }

    public Page<UserEntity> findAll(int page, int pageSize) {
        PageRequest pageRequest = PageRequest.of(page, pageSize);
        return userRepository.findAll(pageRequest);
    }

    public Optional<UserEntity> findById(UUID userId) {
        return userRepository.findById(userId);
    }

    public boolean deleteById(UUID userId) {
        boolean userExists = userRepository.existsById(userId);
        if (userExists) {
            userRepository.deleteById(userId);
        }
        return userExists;
    }


}
