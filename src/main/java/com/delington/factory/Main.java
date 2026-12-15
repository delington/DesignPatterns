package com.delington.factory;

import com.delington.factory.csv.CsvReportJob;
import com.delington.factory.json.JsonReportJob;
import com.delington.factory.markdown.MarkdownReportJob;
import com.delington.factory.xml.XmlReportJob;
import com.delington.factory.yaml.YamlReportJob;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Row> rows = List.of(
                new Row("Laptop", 5),
                new Row("Phone", 12));

        ReportJob csv = new CsvReportJob(';');
        csv.run(rows, "sales");
        // [LOG] Starting export
        // [FILE] sales.csv
        // name;qty
        // Laptop;5
        // Phone;12
        // [LOG] Done, 2 rows
        ReportJob csv2 = new CsvReportJob(',');
        csv2.run(rows, "sales");

        new JsonReportJob().run(rows, "sales");
        // [LOG] Starting export
        // [FILE] sales.json
        // [{"name":"Laptop","qty":5},{"name":"Phone","qty":12}]
        // [LOG] Done, 2 rows

        new XmlReportJob().run(rows, "sales");
        // [LOG] Starting export
        // [FILE] sales.xml
        // <rows><row name="Laptop" qty="5"/><row name="Phone" qty="12"/></rows>
        // [LOG] Done, 2 rows

        new YamlReportJob().run(rows, "sales");
        new MarkdownReportJob().run(rows, "sales");
    }
}
