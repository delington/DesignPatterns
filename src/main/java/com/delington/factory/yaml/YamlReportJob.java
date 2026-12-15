package com.delington.factory.yaml;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;
import com.delington.factory.xml.XmlExporter;

public class YamlReportJob extends ReportJob {

    @Override
    protected Exporter createExporter() {
        return new YamlExporter();
    }
}
