package com.pahanabilling.service.impl;

import java.nio.file.Path;
import java.nio.file.Paths;

final class StoragePaths {
    private StoragePaths() {}

    static final Path DATA_DIR  = Paths.get("data");
    static final Path BILLS_DIR = Paths.get("bills");

    static final Path USERS     = DATA_DIR.resolve("users.csv");
    static final Path CUSTOMERS = DATA_DIR.resolve("customers.csv");
    static final Path ITEMS     = DATA_DIR.resolve("items.csv");
    static final Path BILLS_CSV = DATA_DIR.resolve("bills.csv");
    static final Path TARIFFS   = DATA_DIR.resolve("tariffs.csv");
}
