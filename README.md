# Exe2Jar

<p>
  <a href="https://github.com/drylikov/Exe2Jar/actions/workflows/ci.yml">
    <img src="https://github.com/drylikov/Exe2Jar/actions/workflows/ci.yml/badge.svg?branch=drylikov" alt="CI" />
  </a>
  <img src="https://img.shields.io/badge/Java-8+-ED8B00?logo=openjdk&logoColor=white" alt="Java 8+" />
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT" />
  </a>
</p>

An unpacker for [Jar2Exe](http://www.jar2exe.com/features) Windows executables.

Jar2Exe is a cross-platform wrapper that packages JAR files into Windows, Linux, or macOS executables. This tool recovers the main JAR file from supported executables.

> **Note:** This started as a small educational Java project focused on object-oriented programming.

<p>
  <img src="demo.gif" alt="Exe2Jar demo" />
</p>

## Why Java?

The goal of this project was to practice writing an object-oriented Java application while building something practically useful.

## Disclaimer

This type of wrapper is sometimes used to conceal malware. The objective of this project is to assist with analysis and reverse engineering of such executables.

This tool is created **strictly for educational purposes**. It may be misused, and the author provides no warranty and assumes no liability for any such use. You are responsible for your actions when using this program.

## Usage

```text
Usage : java -jar Exe2Jar.jar <option> <file>
        -h                     : Show usage
        -i <file>              : Show information about the executable
        -u <outputFile> <file> : Unpack the jar file from the executable
```

## Build from Source

Requires **JDK 8** or newer (no external dependencies):

```bash
mkdir -p build/classes dist
find src -name '*.java' > sources.txt
javac -encoding UTF-8 -source 1.8 -target 1.8 -d build/classes @sources.txt
jar cfe dist/Exe2Jar.jar exe2jar.Exe2Jar -C build/classes .
```

You can also open the project directly in Apache NetBeans (Apache Ant configuration is included in `build.xml` and `nbproject/`).

## Support

**Options:**
- No options
- Hide

**Info (`-i`):**
- GUI 32-bit
- GUI 64-bit
- Console 32-bit
- Console 64-bit

**Unpack (`-u`):**
- GUI 32-bit
- GUI 64-bit
- Console 32-bit
- Console 64-bit
- Services 32-bit
- Services 64-bit

## TODO

- Encrypt (coming soon)

## License

[MIT](./LICENSE) © [Denis Rylikov](https://github.com/drylikov)
