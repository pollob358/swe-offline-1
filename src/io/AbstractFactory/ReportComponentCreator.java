package src.io.AbstractFactory;

import src.io.AbstractProducts.Formatter;
import src.io.AbstractProducts.Writer;

public interface ReportComponentCreator {
    Writer createWriter(Formatter formatter);
    Formatter createFormatter();
    default Writer createFullWriter(){
        Formatter formatter=createFormatter();
        return createWriter(formatter);
    }
}
