package com.delington.factory.xml;

import com.delington.factory.Exporter;
import com.delington.factory.Row;

import java.util.List;
import java.util.stream.Collectors;

public class XmlExporter implements Exporter {

    @Override
    public String export(List<Row> rows) {
        return rows.stream()
                .map(r -> "<row name=\"" + r.name() + "\" qty=\"" + r.qty() + "\"/>")
                .collect(Collectors.joining("", "<rows>", "</rows>"));
    }

    @Override
    public String extension() {
        return "xml";
    }
}
