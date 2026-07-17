# 💰 Java Update Expenses

Automated personal expense importer and categorizer.

The application reads CSV files exported from Nubank, classifies expenses, and synchronizes the data with Google Sheets.

## 🚀 Features

* CSV expense processing
* Automatic expense categorization
* Google Sheets API integration
* CLI execution
* AWS Lambda/S3 ready architecture

## 🏗️ Architecture

```text
CSV File
   |
   v
CSV Parser
   |
   v
Category Mapper
   |
   v
Google Sheets API
```

Future serverless flow:

```text
S3 Upload
   |
   v
AWS Lambda
   |
   v
Expense Processing
   |
   v
Google Sheets
```

## 🧠 Categorization

Uses a rule-based classifier with:

* Text normalization
* Token matching
* Merchant-specific rules
* Compound name handling

Examples:

```text
Mercado Livre       -> SHOPPING
Jairolanches        -> RESTAURANTS
Panvel              -> PHARMACY
Supermercado XYZ    -> SUPERMARKETS
```

## 🛠️ Stack

* Java 21
* Gradle
* Google Sheets API
* Apache Commons CSV
* JUnit 5
* AWS Lambda (planned)
* Amazon S3 (planned)

## ▶️ Run

Build:

```bash
./gradlew shadowJar
```

Execute:

```bash
java -jar build/libs/app-fat.jar expenses.csv
```

## 📌 Roadmap

* [x] CSV import
* [x] Expense categorization
* [x] Google Sheets integration
* [ ] AWS Lambda integration
* [ ] S3 event processing
* [ ] AI-based expense classification
* [ ] Internalization
