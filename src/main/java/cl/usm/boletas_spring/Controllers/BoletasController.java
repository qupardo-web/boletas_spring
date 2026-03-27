package cl.usm.boletas_spring.Controllers;

import cl.usm.boletas_spring.Entities.BoletasRequest;
import cl.usm.boletas_spring.Entities.BoletasResponse;
import cl.usm.boletas_spring.Services.BoletasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BoletasController {

    @Autowired
    private BoletasService boletasService;

    @PostMapping("/calcular-neto")
    public ResponseEntity<BoletasResponse> calcularNeto(@RequestBody BoletasRequest request){
        if(request.getValor() <= 0){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        double resultado = boletasService.calcularNeto(request.getValor());

        BoletasResponse response = new BoletasResponse(request.getValor(), (int)resultado);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/calcular-bruto")
    public ResponseEntity<BoletasResponse> calcularBruto(@RequestBody BoletasRequest request){
        if(request.getValor() <= 0){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        double resultado = boletasService.calcularBruto(request.getValor());

        BoletasResponse response = new BoletasResponse((int)resultado, request.getValor());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
