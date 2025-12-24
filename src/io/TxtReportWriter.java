package io;

import model.Expense;
import service.ExpenseRepository;
import service.Summarizer;
import src.io.AbstractFactory.ReportComponentCreator;
import src.io.AbstractProducts.Writer;
import src.io.ConcreteFactory.TxtReportComponentCreator;
import util.TextUtils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Writes plain-text expense reports with ASCII formatting.
 */
public class TxtReportWriter {
     ReportComponentCreator creator=new TxtReportComponentCreator();
     Writer product= creator.createFullWriter();
    public void writeReport(String filePath, ExpenseRepository repository) throws IOException {
        List<Expense> allExpenses = repository.findAll();
        Summarizer summarizer = new Summarizer(allExpenses);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            product.writeHeader(writer);
            product.writeMonthlySummary(writer, summarizer);
            product.writeCategoryBreakdown(writer, summarizer);
            product.writeGrandTotal(writer, summarizer);
            product.writeRecentEntries(writer, allExpenses);
        }

        System.out.println("Text report written to: " + filePath);
    }

}