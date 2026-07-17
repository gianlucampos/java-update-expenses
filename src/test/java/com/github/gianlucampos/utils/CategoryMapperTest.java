package com.github.gianlucampos.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.gianlucampos.models.Category;
import com.github.gianlucampos.models.Expense;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CategoryMapperTest {

    @Test
    @DisplayName("Deve mapear todo CSV")
    void shouldMapFromCSVFile() {
        try (
            Reader reader = Files.newBufferedReader(Path.of("Nubank_2026-06-17.csv"));
            CSVParser csv = CSVFormat.DEFAULT
                .builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get()
                .parse(reader)
        ) {
            List<Expense> expenses = new ArrayList<>();

            for (CSVRecord row : csv) {
                String buyDate = row.get("date");
                String description = row.get("title");
                String amount = row.get("amount");

                Expense expense = new Expense(buyDate, description, amount);
                expenses.add(expense);
            }
            expenses.stream()
                .filter(expense -> expense.getCategory().equals(Category.OUTROS.toString()))
                .forEach(System.out::println);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("Deve mapear transporte")
    void shouldMapTransport() {
        assertEquals(Category.TRANSPORTE, CategoryMapper.map("Uber Uber *Trip Help.U"));
        assertEquals(Category.TRANSPORTE, CategoryMapper.map("Dl *Uberrides"));
        assertEquals(Category.TRANSPORTE, CategoryMapper.map("99 Pop"));
    }

    @Test
    @DisplayName("Deve mapear supermercados")
    void shouldMapSupermarket() {
        assertEquals(Category.SUPERMERCADOS, CategoryMapper.map("Supermercado Guanabara"));
        assertEquals(Category.SUPERMERCADOS, CategoryMapper.map("Carrefour"));
    }

    @Test
    @DisplayName("Deve mapear drogaria")
    void shouldMapDrugstore() {
        assertEquals(Category.DROGARIA, CategoryMapper.map("Panvel Filial"));
        assertEquals(Category.DROGARIA, CategoryMapper.map("Farmácia São João"));
    }

    @Test
    @DisplayName("Deve mapear restaurantes")
    void shouldMapRestaurant() {
        assertEquals(Category.RESTAURANTES, CategoryMapper.map("Restaurante Central"));
        assertEquals(Category.RESTAURANTES, CategoryMapper.map("Fb Salgados"));
        assertEquals(Category.RESTAURANTES, CategoryMapper.map("Panificadora União"));
    }

    @Test
    @DisplayName("Deve mapear serviços")
    void shouldMapServices() {
        assertEquals(Category.SERVICOS, CategoryMapper.map("Rs38 - Lav60 Minutos"));
        assertEquals(Category.SERVICOS, CategoryMapper.map("Mp *Claro"));
    }

    @Test
    @DisplayName("Deve mapear compras")
    void shouldMapShopping() {
        assertEquals(Category.COMPRAS, CategoryMapper.map("Amazon Marketplace"));
        assertEquals(Category.COMPRAS, CategoryMapper.map("Kabum"));
        assertEquals(Category.COMPRAS, CategoryMapper.map("MercadoLivre"));
    }

    @Test
    @DisplayName("Deve mapear vestuário")
    void shouldMapClothing() {
        assertEquals(Category.VESTUARIO, CategoryMapper.map("Loja de Roupas"));
    }

    @Test
    @DisplayName("Deve mapear saúde")
    void shouldMapHealth() {
        assertEquals(Category.SAUDE, CategoryMapper.map("Wellhub"));
        assertEquals(Category.SAUDE, CategoryMapper.map("Consulta Médica"));
    }

    @Test
    @DisplayName("Deve retornar OUTROS quando não encontrar categoria")
    void shouldReturnOthers() {
        assertEquals(Category.OUTROS, CategoryMapper.map("Pix recebido"));
    }

    @Test
    @DisplayName("Deve ignorar acentos e caixa")
    void shouldNormalizeText() {
        assertEquals(Category.DROGARIA, CategoryMapper.map("FARMÁCIA Panvel"));
        assertEquals(Category.RESTAURANTES, CategoryMapper.map("RESTAURÁNTE"));
    }
}
