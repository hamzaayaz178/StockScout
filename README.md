# 📦 StockScout - Android App

StockScout is a simple Android application built to demonstrate working with item master data, alias mapping, and local database synchronization using Room. It simulates how inventory systems manage products identified by internal codes and multiple external aliases (like UPCs or supplier codes).

---

## 🚀 Features

- 🧾 Manage items with internal codes (e.g., `WGT-A`)
- 🔗 Support multiple aliases per item (UPC, supplier codes, etc.)
- 💾 Local database storage using Room
- 🔄 Data synchronization with dummy/local dataset
- 🔍 Easy item lookup structure (ready for barcode search integration)
- 📱 Simple and clean Android architecture

---

## 🏗️ Tech Stack

- Java (Android)
- Room Database
- SQLite (via Room)
- AndroidX
- RecyclerView (if used in UI)
- MVVM-ready structure (can be extended)

---

## 📊 Data Model

Each item contains:

- **itemCode** → Internal unique ID (e.g., `WGT-A`)
- **name** → Item name (e.g., `Widget A`)
- **unit** → Unit type (EA, BOX, PCS)
- **quantity** → Available stock quantity
- **aliases** → Comma-separated list of UPCs / supplier codes

Example:
