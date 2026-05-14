# StockScout

Java Android app demonstrating:

- Alias resolution
- GS1 parsing
- Offline Room persistence
- Retry sync using WorkManager
- Barcode scanning with ZXing

## Features

- Pulls remote items
- Searches by:
  - Item code
  - UPC-A
  - EAN-13
  - GS1 GTIN
  - Plain text aliases
- Pick action decrements quantity
- Offline queue with retry sync

## Mock API

Replace the Retrofit BASE_URL in RetrofitClient.java with:

- mockapi.io
- json-server
- GitHub raw JSON

## Barcode Scanning

ZXing Embedded was chosen because:
- Fast integration
- Stable
- Lightweight

## Unit Tests

Includes tests for:
- UPC alias
- EAN-13 alias
- GS1 parsing
- Item code
- Not found