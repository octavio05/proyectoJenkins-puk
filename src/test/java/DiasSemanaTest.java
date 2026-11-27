/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.diassemanatest.DiasSemana;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertTrue;


/**
 *
 * @author tarde
 */
public class DiasSemanaTest {
    
    @ParameterizedTest
    @CsvSource({
        "lunes",
        "LUNES",
        "LuNeS",
        "martes",
        "MARTES",
        "MaRtEs",
        "miercoles",
        "MIERCOLES",
        "MiErCoLeS",
        "miércoles",
        "MIÉrcoles",
        "jueves",
        "JUEVES",
        "JuEvEs",
        "viernes",
        "VIERNES",
        "ViErNeS"
    })
    void esDiaLaboral(String dia) {
    
        assertTrue(DiasSemana.dia_laboral(dia)); 
       
    }
    
    @ParameterizedTest
    @CsvSource({
        "sabado",
        "SABADO",
        "SaBaDo",
        "sábado",
        "sábADO",
        "domingo",
        "DOMINGO",
        "DoMiNgO"
    })        
    void noEsDiaLaboral(String dia) {
        
        assertFalse(DiasSemana.dia_laboral(dia));
    
    }
    
    @ParameterizedTest
    @CsvSource({
        "estonoesundia",
        "otroTextoquEnOesuNdía",
        "''"
    })
    void noEsDiaDeLaSemana(String dia) {
        
        assertFalse(DiasSemana.dia_laboral(dia));
        
    }
    
    
}
