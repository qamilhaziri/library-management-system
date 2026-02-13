package com.library.libraryapp.controller;

import com.library.libraryapp.dto.AddressDTO;
import com.library.libraryapp.service.AddressService;
import com.library.libraryapp.service.impl.AddressServiceImpl;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/addresses")
public class AddressController {

    private AddressService addressService;

    @PostMapping("createAddress")
    // url: http://localhost:8080/api/addresses/createAddress
    public ResponseEntity<AddressDTO> addAddress(@RequestBody @Valid AddressDTO addressDTO) {
        AddressDTO savedAddressDTO = addressService.createAddress(addressDTO);

        return new ResponseEntity<>(savedAddressDTO, HttpStatus.OK);
    }

    @GetMapping("listAll")
    // url: http://localhost:8080/api/addresses/listAll
    public ResponseEntity<List<AddressDTO>> getAllAddresses() {
       List<AddressDTO> allAddresses = addressService.getAllAddresses();

       return new ResponseEntity<>(allAddresses, HttpStatus.OK);
    }

    @GetMapping("{id}")
    // url: http://localhost:8080/api/addresses/1
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long id) {
        AddressDTO addressDTO = addressService.getAddressById(id);

        return new ResponseEntity<>(addressDTO, HttpStatus.OK);
    }

    @PatchMapping("updateAddress/{id}")
    // url: http://localhost:8080/api/addresses/updateAddress/1
    public ResponseEntity<AddressDTO> updateAddress(@PathVariable Long id, @RequestBody  @Valid AddressDTO addressDTO) {
        addressDTO.setId(id);

        AddressDTO updatedAddress = addressService.updateAddress(addressDTO);

        return new ResponseEntity<>(updatedAddress, HttpStatus.OK);
    }

    @DeleteMapping("deleteAddress/{id}")
    // url: http://localhost:8080/api/addresses/deleteAddress/1
    public ResponseEntity<String> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);

        return new ResponseEntity<>("Address succesfully deleted. ", HttpStatus.OK);
    }


}
