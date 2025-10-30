package ex05;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ex03.Tarefa;

import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        Tarefa tarefa = mapper.readValue(new File("tarefa.json"), Tarefa.class);
        System.out.println(tarefa);
    }

}
