package src.io.ConcreteFactory;

import src.io.AbstractFactory.ReportComponentCreator;
import src.io.AbstractProducts.Formatter;
import src.io.AbstractProducts.Writer;
import src.io.ConcreteProducts.SimpleFormatter;
import src.io.ConcreteProducts.TxtWriter;

public class TxtReportComponentCreator implements ReportComponentCreator {
    @Override
    public Writer createWriter(Formatter formatter) {
        return new TxtWriter(formatter);
    }

    @Override
    public Formatter createFormatter() {
        return new SimpleFormatter();
    }
}
