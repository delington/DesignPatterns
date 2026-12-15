package com.delington.factory.json;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;
import com.delington.factory.Row;
import com.delington.factory.csv.CsvExporter;

import java.util.List;

public class JsonReportJob extends ReportJob {

    @Override
    protected Exporter createExporter() {
        return new JsonExporter();
    }
}
