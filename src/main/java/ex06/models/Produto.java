package ex06.models;

import ex06.interfaces.Avaliavel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Produto implements Avaliavel {

    private String idProduto;
    private String nome;

    @Override
    public String getDescricao() {
        return String.format("Produto[código=%s, nome=%s]", idProduto, nome);
    }
}
