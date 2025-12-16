# Translator

## Overview

Pig Latin Translator is a Java program that converts input text into Pig Latin according to rules specified in the assignment write-up. The program supports translating individual strings as well as processing text files line by line.

The implementation consists of a single public class with methods for translation, file processing, and program execution via the command line.

---

## Class Structure

### Pig Latin Translator

A public class responsible for:
- Translating strings into Pig Latin
- Reading text files and translating each line
- Handling command-line input

This class extends `java.lang.Object`.

---

## Constructor

### `Translator()`

Creates a new `Translator` object.  
No parameters are required.

---

## Methods

### `String translate(String inputString)`

Converts the given input string into Pig Latin.

**Parameters**
- `inputString`: A string to be translated into Pig Latin.

**Returns**
- A `String` containing the Pig Latin translation of `inputString`.

---

### `static void processLinesInFile(String filename)`

Reads a text file line by line, translates each line into Pig Latin, and prints the translated output.

**Parameters**
- `filename`: The name of the text file to be read.

**Behavior**
- Opens the specified file  
- Reads each line sequentially  
- Invokes `translate()` on each line  
- Prints the translated Pig Latin output to standard output  

---

### `static void main(String[] args)`

Program entry point.

**Parameters**
- `args`: Command-line arguments. The input may be either:
  - A text file name, or
  - A number (handled according to assignment specifications)

**Behavior**
- Checks whether the provided argument is a `.txt` file  
- If a file is detected, processes it using `processLinesInFile`  
- Otherwise, handles input according to assignment rules  

---

## Usage

### Compile
```bash
javac Translator.java
