package ex06.models;

import ex06.interfaces.Avaliavel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Servico implements Avaliavel {
    private String idServico;
    private String tipo;

    @Override
    public String getDescricao() {
        return String.format("Serviço[código=%s, nome=%s]", idServico, tipo);
    }
}
