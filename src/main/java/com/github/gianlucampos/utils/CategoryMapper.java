package com.github.gianlucampos.utils;

import com.github.gianlucampos.models.Category;
import java.text.Normalizer;
import java.util.List;
import java.util.Map;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public Category map(String description) {
        String normalized = normalize(description);

        return RULES.entrySet().stream()
            .filter(entry -> entry.getValue().stream()
                .anyMatch(normalized::contains))
            .map(Map.Entry::getKey)
            .findFirst()
            .orElse(Category.OUTROS);
    }

    private static final Map<Category, List<String>> RULES = Map.of(
        Category.TRANSPORTE, List.of("uber", "99", "taxi"),
        Category.SUPERMERCADOS, List.of("supermercado", "guanabara", "carrefour"),
        Category.DROGARIA, List.of("panvel", "farmacia", "drogaria"),
        Category.RESTAURANTES, List.of("restaurante", "salgado", "lancheria"),
        Category.SERVICOS, List.of("lav", "servico"),
        Category.COMPRAS, List.of("amazon", "shop", "loja"),
        Category.VESTUARIO, List.of("roupa", "vest"),
        Category.SAUDE, List.of("clinica", "consulta")
    );

    private static String normalize(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "")
            .toLowerCase();
    }
}
