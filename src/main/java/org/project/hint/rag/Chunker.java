package org.project.hint.rag;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Chunker {

    // Разбиение документа на фрагменты по смысловым границам (заголовки, пустые строки, пункты списка):
    // одна мысль = один фрагмент, 300–800 символов, без overlap; в начало фрагмента подставляется заголовок документа
    public List<String> split(String title, String text) {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
