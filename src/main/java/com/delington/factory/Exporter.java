package com.delington.factory;

import java.util.List;

public interface Exporter {
    String export(List<Row> rows);
    String extension();
}
