package steps;

import io.cucumber.java.ParameterType;

public class ParameterTypes {
    
    @ParameterType("\\d+\\.\\d+")
    public Double valor(String valor) {
        return Double.parseDouble(valor);
    }
}
