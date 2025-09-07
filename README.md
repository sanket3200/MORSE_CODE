# Morse Code Encoder/Decoder

A simple **Java console application** that converts between **English text** and **Morse code**.
It supports both **encoding** text into Morse code and **decoding** Morse code back to text.

---

## 📑 Table of Contents

* [Introduction](#introduction)
* [Features](#features)
* [Installation](#installation)
* [Usage](#usage)
* [Examples](#examples)
* [Dependencies](#dependencies)
* [Configuration](#configuration)
* [Performance Notes](#performance-notes)
* [Troubleshooting](#troubleshooting)
* [Contributors](#contributors)

---

## 🚀 Introduction

This project implements a **bidirectional Morse code translator** in Java. Instead of using a `Map`, it leverages **parallel string arrays** for Morse symbols and English characters, demonstrating a beginner-friendly approach to data mapping.

---

## ✨ Features

* Encode **English text** into Morse code.
* Decode **Morse code** into English text.
* Handles **letters (A–Z)** and **numbers (0–9)**.
* Uses `/` to separate words in Morse code.
* Console-based **menu-driven interface**.

---

## 🛠 Installation

1. Clone or download this repository:

   ```bash
   git clone https://github.com/sanket3200/MORSE_CODE.git
   cd morse-code-java
   ```
2. Compile the Java file:

   ```bash
   javac Morse.java
   ```
3. Run the program:

   ```bash
   java Morse
   ```

---

## 📖 Usage

When running the program, you’ll see a menu:

```
1. Decode Morse to Text
2. Encode Text to Morse
3. Exit
```

* Select **1** → Enter Morse code (use spaces between letters, `/` between words).
* Select **2** → Enter plain text (letters and numbers).
* Select **3** → Exit program.

---

## 📝 Examples

**Encoding text to Morse**:

```
Enter the text to encode:
HELLO WORLD
Encoded Morse Output: .... . .-.. .-.. --- / .-- --- .-. .-.. -..
```

**Decoding Morse to text**:

```
Enter the Morse code to decode:
.... . .-.. .-.. --- / .-- --- .-. .-.. -..
Decoded Output: HELLO WORLD
```

---

## 📦 Dependencies

* Java **JDK 8+** (or any newer version).
* No external libraries required.

---

## ⚙️ Configuration

* Word separator in Morse: `/`
* Letter separator in Morse: space (` `)
* Unsupported characters return `?`.

---

## ⚡ Performance Notes

This project uses **parallel arrays** (`MORSE_CODES` and `ENGLISH_CHARS`) instead of a `HashMap`.

**Pros**:

* Simple to implement for beginners.
* Clear, step-by-step logic with loops.
* No additional data structures required.

**Cons**:

* Lookup time is **O(n)** (linear search).
* For larger datasets, this approach becomes inefficient.
* A `HashMap` would allow **O(1)** lookups and be more scalable.

👉 For educational purposes, arrays are fine.
👉 For production or performance-critical applications, prefer `HashMap` for faster translation.

---

## 🐞 Troubleshooting

* **Problem:** Output shows `?` instead of a character.

  * **Solution:** The character is not supported (only A–Z and 0–9).

* **Problem:** Input not recognized.

  * **Solution:** Ensure letters are separated by spaces, and words by `/`.

---

## 👥 Contributors

* Sanket Chopade (Author & Developer)

---
