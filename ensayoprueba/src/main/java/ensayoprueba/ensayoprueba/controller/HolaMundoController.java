package ensayoprueba.ensayoprueba.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
public class HolaMundoController {

    @GetMapping("/holamundo")
    public String holaMundo(){
        return "Este es un ensayo para la prueba";
    }
    

}



