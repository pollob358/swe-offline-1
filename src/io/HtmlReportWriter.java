package io;

import model.Expense;
import service.ExpenseRepository;
import service.Summarizer;
import src.io.AbstractFactory.ReportComponentCreator;
import src.io.AbstractProducts.Writer;
import src.io.ConcreteFactory.HtmlReportContentCreator;
import src.io.ReportWriter;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Writes HTML expense reports with basic inline styling.
 */
public class HtmlReportWriter implements ReportWriter {
    ReportComponentCreator creator = new HtmlReportContentCreator();
    Writer product = creator.createFullWriter();

    public void writeReport(String filePath, ExpenseRepository repository) throws IOException {
        List<Expense> allExpenses = repository.findAll();
        Summarizer summarizer = new Summarizer(allExpenses);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            product.writeHeader(writer);
            product.writeMonthlySummary(writer, summarizer);
            product.writeCategoryBreakdown(writer, summarizer);
            product.writeGrandTotal(writer, summarizer);
            product.writeRecentEntries(writer, allExpenses);
            writeHtmlFooter(writer);
        }

        System.out.println("HTML report written to: " + filePath);
    }

    private void writeHtmlFooter(BufferedWriter writer) throws IOException {
        writer.write("</body>\n</html>\n");
    }

}