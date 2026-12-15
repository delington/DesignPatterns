package com.delington.factory;

import java.util.List;

public abstract class ReportJob {

    void run(List<Row> rows, String fileName) {
        Exporter exporter = createExporter();

        System.out.println("[LOG] Starting export");
        String content = exporter.export(rows);
        System.out.println("[FILE] " + fileName + "." + exporter.extension());
        System.out.println(content);
        System.out.println("[LOG] Done, " + rows.size() + " rows");
    }

    protected abstract Exporter createExporter();

}
