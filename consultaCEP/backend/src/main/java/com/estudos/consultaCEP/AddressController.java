package com.estudos.consultaCEP;

import com.estudos.consultaCEP.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/consulta")
    public Object consultaCEP(@RequestParam String cep) {

        return addressService.search(cep);

    }

}
