package ex03;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tarefa {

    private String descricao;
    private boolean concluida;
    private String pessoaResponsavel;

}
