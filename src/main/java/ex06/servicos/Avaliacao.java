package ex06.servicos;

import ex06.interfaces.Avaliavel;
import lombok.RequiredArgsConstructor;

public class Avaliacao<T extends Avaliavel> {

    private final T itemAvaliado;
    private final int nota;
    private final String comentario;

    public Avaliacao(T itemAvaliado, int nota, String comentario) {
        this.itemAvaliado = itemAvaliado;

        if(nota < 0 || nota > 10){
            throw new IllegalArgumentException("A nota deve ser entra 0 e 10");
        }
        this.nota = nota;
        this.comentario = comentario;
    }

    public T getItemAvaliado() {
        return itemAvaliado;
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    @Override
    public String toString(){
        return String.format("Avaliação para o item: [%s] | Nota: %d | Comentário: %s",
                itemAvaliado.getDescricao(),
                nota,
                comentario != null ? comentario : "Sem comentário");
    }
}
