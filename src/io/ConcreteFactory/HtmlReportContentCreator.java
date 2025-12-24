package src.io.ConcreteFactory;

import src.io.AbstractFactory.ReportComponentCreator;
import src.io.AbstractProducts.Formatter;
import src.io.AbstractProducts.Writer;
import src.io.ConcreteProducts.HtmlWriter;
import src.io.ConcreteProducts.SimpleFormatter;

public class HtmlReportContentCreator implements ReportComponentCreator {
    @Override
    public Writer createWriter(Formatter formatter) {
        return new HtmlWriter(formatter);
    }

    @Override
    public Formatter createFormatter() {
        return new SimpleFormatter();
    }
}
