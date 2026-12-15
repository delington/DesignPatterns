package com.delington.factory.csv;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;

public class CsvReportJob extends ReportJob {

    @Override
    protected Exporter createExporter() {
        return new CsvExporter(';');
    }
}
