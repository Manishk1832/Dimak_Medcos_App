package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.AddressRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.AddressResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Address;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.AddressRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    // ✅ Add address
    @Transactional
    public AddressResponseDto addAddress(AddressRequestDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not Found"));

        Address newAddress = new Address();
        newAddress.setStreet(dto.getStreet());
        newAddress.setCity(dto.getCity());
        newAddress.setState(dto.getState());
        newAddress.setPinCode(dto.getPinCode());
        newAddress.setAddressType(dto.getAddressType());
        newAddress.setCountry("India");
        newAddress.setUser(user);

        Address savedAdd = addressRepository.save(newAddress);
        return new AddressResponseDto("Address successfully added!", 200, savedAdd);
    }

    // ✅ Update address (by ID)
    @Transactional
    public AddressResponseDto updateAddress(UUID addressId, AddressRequestDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository.findByAddressIdAndUser(addressId, user).orElseThrow(() -> new RuntimeException("Address not found"));

        // update fields
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPinCode(dto.getPinCode());
        address.setAddressType(dto.getAddressType());
        address.setCountry("India");

        Address updatedAddress = addressRepository.save(address);
        return new AddressResponseDto("Address successfully updated!", 200, updatedAddress);
    }

    // ✅ Get all addresses of user
    public List<Address> getAddress() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        return addressRepository.findByUser(user);
    }

    public List<Address> getAddressByUserId(UUID userId){
        User user  = userRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("User not found!"));
        return addressRepository.findByUser(user);
    }

    @Transactional
    public AddressResponseDto deleteByAddressId(UUID addressId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found!"));
        addressRepository.delete(address);

        return new AddressResponseDto("Address deleted successfully!", 200, null);
    }



}
