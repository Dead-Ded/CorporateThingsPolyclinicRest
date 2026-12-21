package ru.daniel.example.polyclinic.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.JacksonXmlModule;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.http.converter.xml.MappingJackson2XmlHttpMessageConverter;
import ru.daniel.example.polyclinic.model.Doctor;
import ru.daniel.example.polyclinic.model.Patient;
import ru.daniel.example.polyclinic.model.Room;
import ru.daniel.example.polyclinic.rest.ApiError;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

// XML-конвертер, который добавляет ссылку на XSL в начало ответа (задание 5)
public class XslXmlConverter extends MappingJackson2XmlHttpMessageConverter {

    // имя сущности в XML: корневой тег и имя XSL-файла
    private static final Map<Class<?>, String> XML_NAMES = Map.of(
            Patient.class, "patient",
            Doctor.class, "doctor",
            Room.class, "room",
            ApiError.class, "error");

    public XslXmlConverter() {
        super(createXmlMapper());
    }

    private static XmlMapper createXmlMapper() {
        JacksonXmlModule module = new JacksonXmlModule();
        // элементы списка без лишней обертки
        module.setDefaultUseWrapper(false);
        XmlMapper mapper = new XmlMapper(module);
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        // не закрывать поток после записи одного элемента списка
        mapper.disable(JsonGenerator.Feature.AUTO_CLOSE_TARGET);
        return mapper;
    }

    @Override
    protected void writeInternal(Object object, Type type, HttpOutputMessage outputMessage)
            throws IOException, HttpMessageNotWritableException {
        boolean isList = object instanceof List;
        Class<?> itemClass = isList ? itemClass(type, (List<?>) object) : object.getClass();
        String name = xmlName(itemClass);
        String rootName = isList ? name + "s" : name;

        OutputStream body = outputMessage.getBody();

        // заголовок XML и ссылка на XSL-преобразование
        StringBuilder header = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        if (XML_NAMES.containsKey(itemClass)) {
            header.append("<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/")
                    .append(name).append(".xsl\"?>\n");
        }
        body.write(header.toString().getBytes(StandardCharsets.UTF_8));

        try {
            ObjectWriter writer = getObjectMapper().writer();
            if (isList) {
                // корневой тег списка пишем сами: <patients><patient>...</patient></patients>
                body.write(("<" + rootName + ">\n").getBytes(StandardCharsets.UTF_8));
                for (Object item : (List<?>) object) {
                    writer.withRootName(name).writeValue(body, item);
                    body.write('\n');
                }
                body.write(("</" + rootName + ">").getBytes(StandardCharsets.UTF_8));
            } else {
                writer.withRootName(name).writeValue(body, object);
            }
        } catch (JsonProcessingException e) {
            throw new HttpMessageNotWritableException("Не удалось сериализовать объект в XML", e);
        }
    }

    // класс элемента списка берём из generic-типа возвращаемого значения метода
    private Class<?> itemClass(Type type, List<?> list) {
        if (type instanceof ParameterizedType) {
            Type arg = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (arg instanceof Class) {
                return (Class<?>) arg;
            }
        }
        if (!list.isEmpty()) {
            return list.get(0).getClass();
        }
        return Object.class;
    }

    private String xmlName(Class<?> clazz) {
        String name = XML_NAMES.get(clazz);
        return name != null ? name : clazz.getSimpleName().toLowerCase();
    }
}