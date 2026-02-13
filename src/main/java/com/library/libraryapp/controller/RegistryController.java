package com.library.libraryapp.controller;

import com.library.libraryapp.dto.RegisterDTO;
import com.library.libraryapp.service.RegisterService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("api/registers")
public class RegistryController {

    private RegisterService registerService;

    @PostMapping("createRegister")
    // url: http://localhost:8080/api/registers/createRegister
    public ResponseEntity<RegisterDTO> createRegister(@RequestBody @Valid RegisterDTO registerDTO) {
        RegisterDTO register = registerService.createRegister(registerDTO);

        return new ResponseEntity<>(register, HttpStatus.CREATED);
    }

    @GetMapping("listAll")
    // url: http://localhost:8080/api/registers/listAll
    public ResponseEntity<List<RegisterDTO>> getAllRegisters() {
        List<RegisterDTO> registers = registerService.getAllRegisters();

        return new ResponseEntity<>(registers, HttpStatus.OK);
    }

    @GetMapping("{id}")
    // url: http://localhost:8080/api/registers/1
    public ResponseEntity<RegisterDTO> getRegisterById(@PathVariable Long id) {
        RegisterDTO register = registerService.getRegisterById(id);

        return new ResponseEntity<>(register, HttpStatus.OK);
    }

    @PatchMapping("updateRegister/{id}")
    // url: http://localhost:8080/api/registers/updateRegister/1
    public ResponseEntity<RegisterDTO> updateRegister(@PathVariable Long id, @RequestBody RegisterDTO registerDTO) {
        registerDTO.setId(id);
        RegisterDTO register = registerService.updateRegister(registerDTO);

        return new ResponseEntity<>(register, HttpStatus.OK);
    }

    @DeleteMapping("deleteRegister/{id}")
    // url: http://localhost:8080/api/registers/deleteRegister/1
    public ResponseEntity<String> deleteRegister(@PathVariable Long id) {
        registerService.deleteRegister(id);

        return new ResponseEntity<>("Checkout register deleted.",HttpStatus.OK);
    }

    @GetMapping("member/{memberId}")
    // url: http://localhost:8080/api/registers/member/1
    public ResponseEntity<List<RegisterDTO>> getRegistersByMember(@PathVariable Long memberId) {
        List<RegisterDTO> registers = registerService.getRegisterByMemberId(memberId);

        return new ResponseEntity<>(registers, HttpStatus.OK);
    }

    @GetMapping("book/{bookId}")
    // url: http://localhost:8080/api/registers/book/1
    public ResponseEntity<List<RegisterDTO>> getRegistersByBook(@PathVariable Long bookId) {
        List<RegisterDTO> registers = registerService.getRegisterByBookId(bookId);

        return new ResponseEntity<>(registers, HttpStatus.OK);
    }


}
