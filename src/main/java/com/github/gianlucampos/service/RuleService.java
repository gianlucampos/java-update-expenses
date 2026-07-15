package com.github.gianlucampos.service;

import com.github.gianlucampos.models.Expense;
import com.github.gianlucampos.utils.FileNameParser;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

@Slf4j
@AllArgsConstructor
public class RuleService {

    private final SheetsService sheetsService;

    public void updateExpenses(String fileName) {
        try (
            Reader reader = Files.newBufferedReader(Path.of(fileName));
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
                log.info("Expense: {}", expense);
            }
            List<List<Object>> rows = expenses.stream().map(
                expense -> List.<Object>of(
                    expense.getBuyDate(),
                    expense.getDescription(),
                    expense.getAmount(),
                    expense.getCategory()
                )
            ).toList();
            String sheetName = FileNameParser.extractMonth(fileName);
            sheetsService.duplicateSheet(sheetName);
            sheetsService.updateSheet(rows, sheetName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
