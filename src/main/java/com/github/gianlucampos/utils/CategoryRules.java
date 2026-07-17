package com.github.gianlucampos.utils;

import com.github.gianlucampos.models.Category;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryRules {

    public static final Map<Category, List<String>> RULES = new LinkedHashMap<>();

    static {
        RULES.put(Category.COMPRAS, List.of(
            "amazon",
            "shop",
            "butiferro",
            "eletronica",
            "mercadolivre",
            "mercado livre",
            "kabum",
            "shopee",
            "papelaria",
            "material",
            "Americanas",
            "Sulpar",
            "Lojamotorolabr",
            "Atacado",
            "Clip",
            "Authentical",
            "Ferragem"
        ));

        RULES.put(Category.DROGARIA, List.of(
            "panvel",
            "farmacia",
            "drogaria",
            "farma",
            "vitamina",
            "Raia"
        ));

        RULES.put(Category.SAUDE, List.of(
            "clinica",
            "consulta",
            "wellhub",
            "sociedade portuguesa"
        ));

        RULES.put(Category.SERVICOS, List.of(
            "lav60",
            "servico",
            "fibra",
            "claro",
            "Gas Marrinhas",
            "Hbo",
            "Instalação",
            "Osirnet"
        ));

        RULES.put(Category.SUPERMERCADOS, List.of(
            "supermercado",
            "guanabara",
            "carrefour",
            "super",
            "fruteira",
            "feira",
            "carnes",
            "treichel",
            "Marciodasilva",
            "Stephan Lubke",
            "Nestorhosser",
            "Madelemhenzel",
            "Diegoportovergara",
            "Darifeirante",
            "Jonasmilachporath",
            "Eraldohartwig",
            "Otiliamaria",
            "Matheusaviladasil",
            "Ermino Alves Fonseca",
            "Acimar Hammes",
            "Cachoeirense",
            "Peruzzo"
        ));

        RULES.put(Category.RESTAURANTES, List.of(
            "restaurante",
            "salgado",
            "salgados",
            "lancheria",
            "lanche",
            "panificadora",
            "padaria",
            "pub",
            "bar",
            "jim",
            "subway",
            "konitos",
            "Comer",
            "Los Chapas",
            "Santa Hora",
            "Dom Bom",
            "Ifd",
            "Aldrighi",
            "Yoshake",
            "Cafe",
            "Boteco"
        ));

        RULES.put(Category.TRANSPORTE, List.of(
            "uber",
            "99",
            "taxi",
            "uberrides",
            "passagem",
            "postos",
            "embaixador"
        ));

        RULES.put(Category.VESTUARIO, List.of(
            "roupa",
            "vest",
            "Modas",
            "Havan"
        ));
    }
}
