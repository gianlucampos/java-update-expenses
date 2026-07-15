package com.github.gianlucampos;

import com.github.gianlucampos.config.AppConfig;

public class Main {

    public static void main(String[] args) {
        String param = args.length == 0 ? null : args[0];
        AppConfig.ruleService().updateExpenses(param);
    }
}
