package crud.filmes.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;

public class JsonService {

    public ObjectMapper mapper = mapper();

    public ObjectMapper mapper() {
        ObjectMapper mapper = new ObjectMapper();
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addDeserializer(LocalDate.class,
                new LocalDateDeserializer(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        javaTimeModule.addSerializer(LocalDate.class,
                new LocalDateSerializer(DateTimeFormatter.ofPattern("'São Paulo, 'dd' de 'MMMM' de 'yyyy")));
        javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern("HHmm")));
        javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern("HHmm")));
        mapper.registerModule(javaTimeModule);
        return mapper;
    }

    // objeto -> json
    public String json(Object o) throws IOException {
        return mapper.writeValueAsString(o);
    }

    // objeto -> json
    public String jsonFormatado(Object o) throws IOException {
        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(o);
    }
    // objeto -> json
    public void json(File file, Object o) throws IOException {
        mapper.writeValue(file, o);
    }
    // objeto -> json
    public void jsonFormatado(File file, Object o) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file,o);
    }
    // json -> objeto
    public <T> T objeto(String json, Class<T> clazz) throws IOException {
        return mapper.readValue(json,clazz);
    }
    // json -> objeto
    public <T> T objeto(File fileJson, Class<T> clazz) throws IOException {
        return mapper.readValue(fileJson,clazz);

    }
}
