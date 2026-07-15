package com.github.gianlucampos.service;

import static com.github.gianlucampos.utils.UtilConstants.RANGE;
import static com.github.gianlucampos.utils.UtilConstants.SOURCE_SHEET_ID;
import static com.github.gianlucampos.utils.UtilConstants.SPREADSHEET_ID;

import com.github.gianlucampos.exception.SheetsException;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.AddSheetRequest;
import com.google.api.services.sheets.v4.model.BatchUpdateSpreadsheetRequest;
import com.google.api.services.sheets.v4.model.DuplicateSheetRequest;
import com.google.api.services.sheets.v4.model.Request;
import com.google.api.services.sheets.v4.model.SheetProperties;
import com.google.api.services.sheets.v4.model.ValueRange;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
public class SheetsService {

    public static final String MAJOR_DIMENSION = "ROWS";
    public static final String VALUE_INPUT_OPTION = "USER_ENTERED";

    private final Sheets sheets;

    public void createSheet(String sheetName) {
        try {
            AddSheetRequest addSheetRequest = new AddSheetRequest()
                .setProperties(new SheetProperties().setTitle(sheetName));

            BatchUpdateSpreadsheetRequest request = new BatchUpdateSpreadsheetRequest()
                .setRequests(
                    List.of(new Request().setAddSheet(addSheetRequest))
                );

            sheets.spreadsheets()
                .batchUpdate(SPREADSHEET_ID, request)
                .execute();

            log.info("✅ Spreadsheet created: {}", sheetName);
        } catch (Exception e) {
            log.error("❌ Error creating spreadsheet", e);
            throw new SheetsException(e);
        }
    }

    public void updateSheet(List<List<Object>> rows, String sheetName) {
        try {
            String range = sheetName.concat(RANGE);
            ValueRange body = new ValueRange();
            body.setValues(rows);
            body.setMajorDimension(MAJOR_DIMENSION);
            sheets.spreadsheets().values()
                .update(SPREADSHEET_ID, range, body)
                .setValueInputOption(VALUE_INPUT_OPTION)
                .execute();
            log.info("Successful update!");
        } catch (Exception e) {
            log.error("Failed update!", e);
            throw new SheetsException(e);
        }
    }

    public void duplicateSheet(String sheetName) {
        try {
            DuplicateSheetRequest duplicate = new DuplicateSheetRequest()
                .setSourceSheetId(SOURCE_SHEET_ID)
                .setNewSheetName(sheetName);

            Request request = new Request().setDuplicateSheet(duplicate);
            BatchUpdateSpreadsheetRequest body = new BatchUpdateSpreadsheetRequest().setRequests(List.of(request));

            sheets.spreadsheets()
                .batchUpdate(SPREADSHEET_ID, body)
                .execute();
        } catch (Exception e) {
            log.error("Failed update!", e);
            throw new SheetsException(e);
        }
    }
}
