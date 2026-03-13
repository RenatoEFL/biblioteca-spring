package cl.duoc.ejemplo.Holamundo.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HolamundoController {
@GetMapping ("/hola")
    public String holaMundo(){
        return "PatoTraidor";
}
}
