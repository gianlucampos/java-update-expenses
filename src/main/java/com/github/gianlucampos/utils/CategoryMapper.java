package com.github.gianlucampos.utils;

import com.github.gianlucampos.models.Category;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public Category map(String description) {
        String normalized = normalize(description);
        Set<String> tokens = tokenize(description);

        return CategoryRules.RULES.entrySet().stream()
            .filter(entry -> matches(entry.getValue(), normalized, tokens))
            .map(Map.Entry::getKey)
            .findFirst()
            .orElse(Category.OUTROS);
    }


    private boolean matches(List<String> keywords, String normalized, Set<String> tokens) {
        return keywords.stream()
            .map(CategoryMapper::normalize)
            .anyMatch(keyword -> {

                // Ex: "mercado livre", "santa hora"
                if (keyword.contains(" ")) {
                    return normalized.contains(keyword);
                }

                // Ex: "jairolanches", "restaurantee"
                return tokens.stream()
                    .anyMatch(token -> matchToken(token, keyword));
            });
    }


    private boolean matchToken(String token, String keyword) {

        // Palavras pequenas são perigosas
        // Ex: bar, 99
        if (keyword.length() <= 3) {
            return token.equals(keyword);
        }

        return token.equals(keyword)
            || token.startsWith(keyword)
            || token.endsWith(keyword)
            || token.endsWith(keyword + "s");
    }


    private Set<String> tokenize(String text) {
        return Arrays.stream(normalize(text).split("[^a-z0-9]+"))
            .filter(token -> !token.isBlank())
            .collect(Collectors.toSet());
    }


    private String normalize(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "")
            .toLowerCase();
    }
}
