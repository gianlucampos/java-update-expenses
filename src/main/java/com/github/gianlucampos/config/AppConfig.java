package com.github.gianlucampos.config;

import com.github.gianlucampos.service.RuleService;
import com.github.gianlucampos.service.SheetsService;

public class AppConfig {

    private static final RuleService ruleService;
    private static final SheetsService sheetsService;
    private static final SheetsFactory sheetsFactory;

    static {
        sheetsFactory = new SheetsFactory();
        sheetsService = new SheetsService(sheetsFactory.createSheetsService());
        ruleService = new RuleService(sheetsService);
    }

    public static RuleService ruleService() {
        return ruleService;
    }
}
