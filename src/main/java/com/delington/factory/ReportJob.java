package com.delington.factory;

import java.util.List;
import java.util.Objects;

public abstract class ReportJob<Exporter> {

    final public void run(List<Row> rows, String fileName) {
        Objects.requireNonNull(rows, "[LOG] Input rows are null!");

        Exporter exporter = createExporter();

        System.out.println("[LOG] Starting export");
        String content = exporter.export(rows);
        System.out.println("[FILE] " + fileName + "." + exporter.extension());
        System.out.println(content);
        System.out.println("[LOG] Done, " + rows.size() + " rows");
        System.out.println("------------------------------");
    }

    protected abstract Exporter createExporter();

}
