package ex06.models;

import ex06.interfaces.Avaliavel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Assinatura implements Avaliavel {
    private String idPlano;
    private String nomePlano;

    @Override
    public String getDescricao() {
        return "Assinatura: Plano " + nomePlano;
    }
}
