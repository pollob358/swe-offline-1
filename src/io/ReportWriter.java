package src.io;

import java.io.IOException;

public interface ReportWriter {
    void writeReport(String filePath, service.ExpenseRepository repository) throws IOException;
}
