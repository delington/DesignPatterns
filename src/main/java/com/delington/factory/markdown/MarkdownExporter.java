package com.delington.factory.markdown;

import com.delington.factory.Exporter;
import com.delington.factory.Row;

import java.util.List;
import java.util.stream.Collectors;

public class MarkdownExporter implements Exporter {

    @Override
    public String export(List<Row> rows) {
        return rows.stream()
                .map(r -> "\n- name: " + r.name() + " qty: " + r.qty())
                .collect(Collectors.joining("", "", ""));
    }

    @Override
    public String extension() {
        return "md";
    }
}
