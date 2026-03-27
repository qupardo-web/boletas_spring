package cl.usm.boletas_spring.Entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BoletasResponse implements Serializable {

    private int valorBruto;
    private int valorLiquido;


}
