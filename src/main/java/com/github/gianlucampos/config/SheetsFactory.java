package com.github.gianlucampos.config;

import static com.github.gianlucampos.utils.UtilConstants.APPLICATION_NAME;

import com.github.gianlucampos.exception.SheetsException;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SheetsFactory {

    public Sheets createSheetsService() {
        try {
            GoogleCredentials credentials = loadCredentials();

            return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
            )
                .setApplicationName(APPLICATION_NAME)
                .build();
        } catch (Exception e) {
            throw new SheetsException("Failed to create Sheets client", e);
        }
    }

    private GoogleCredentials loadCredentials() throws IOException {
        String credentialsJson = System.getenv("GOOGLE_SHEETS_CREDENTIALS");
        if (credentialsJson == null || credentialsJson.isBlank()) {
            throw new SheetsException("Google Sheets credentials not set");
        }
        try (var inputStream = new ByteArrayInputStream(credentialsJson.getBytes(StandardCharsets.UTF_8))) {
            return GoogleCredentials.fromStream(inputStream).createScoped(SheetsScopes.SPREADSHEETS);
        }
    }
}
