package com.delington.factory.markdown;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;

public class MarkdownReportJob extends ReportJob {

    @Override
    protected Exporter createExporter() {
        return new MarkdownExporter();
    }
}
