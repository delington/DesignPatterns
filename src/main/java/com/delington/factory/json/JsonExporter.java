package com.delington.factory.json;

import com.delington.factory.Exporter;
import com.delington.factory.Row;

import java.util.List;
import java.util.stream.Collectors;

public class JsonExporter implements Exporter {

    @Override
    public String export(List<Row> rows) {
        return rows.stream()
                .map(r -> "{\"name\":\"" + r.name() + "\",\"qty\":" + r.qty() + "}")
                .collect(Collectors.joining(",", "[", "]"));
    }

    @Override
    public String extension() {
        return "json";
    }
}
