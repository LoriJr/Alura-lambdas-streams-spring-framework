package ex04;

import com.fasterxml.jackson.databind.ObjectMapper;
import ex03.Tarefa;

import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args) throws IOException {

        Tarefa tarefa = new Tarefa("lavar o carro", true, "junior");
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File("tarefa.json"), tarefa);
        System.out.println(tarefa);
    }
}
