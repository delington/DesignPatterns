package com.delington.factory.csv;

import com.delington.factory.Exporter;
import com.delington.factory.Row;

import java.util.List;

public class CsvExporter implements Exporter {
    private final char delimiter;

    public CsvExporter(char delimiter) {
        this.delimiter = delimiter;
    }

    @Override
    public String export(List<Row> rows) {
        StringBuilder sb = new StringBuilder("name" + delimiter + "qty");
        for (Row r : rows) {
            sb.append('\n').append(r.name()).append(delimiter).append(r.qty());
        }
        return sb.toString();
    }

    @Override
    public String extension() {
        return "csv";
    }
}
