package com.ejemplo.holamundo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolamundoController {

    @GetMapping("/")
    public String hola() {
        return "<h1>Hola Mundo</h1>";
    }
}
