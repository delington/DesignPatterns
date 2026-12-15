package com.delington.factory.xml;

import com.delington.factory.Exporter;
import com.delington.factory.ReportJob;
import com.delington.factory.Row;
import com.delington.factory.json.JsonExporter;

import java.util.List;

public class XmlReportJob extends ReportJob {

    @Override
    protected Exporter createExporter() {
        return new XmlExporter();
    }
}
