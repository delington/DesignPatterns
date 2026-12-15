package com.delington.factory.csv;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;

public class CsvReportJob extends ReportJob {

    final char delimiter;

    public CsvReportJob(char delimiter) {
        this.delimiter = delimiter;
    }

    @Override
    protected Exporter createExporter() {
        return new CsvExporter(delimiter);
    }
}
