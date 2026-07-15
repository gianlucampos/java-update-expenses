package com.github.gianlucampos.models;

import com.github.gianlucampos.utils.CategoryMapper;
import lombok.Builder;
import lombok.Data;

@Data
public class Expense {

    private String buyDate;
    private String description;
    private String amount;
    private String category;

    public Expense(String buyDate, String description, String amount) {
        this.buyDate = buyDate;
        this.description = description;
        this.amount = amount.replace(",", ".");
        this.category = CategoryMapper.map(this.description).toString();
    }

}
