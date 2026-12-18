# Andhra Pradesh Temple Directory — Java WAR practice project

A government-portal-inspired educational directory for ten notable temples in Andhra Pradesh.
Built with Java 21, Maven, Jakarta Servlet 6, JSP, HTML and CSS. No database is used.

> **Important:** This is an independent practice/demo application. It is not an official Government of Andhra Pradesh or Endowments Department website, and it does not provide official bookings, donations, live timings or government services. Temple descriptions are short summaries; follow each official reference for authoritative and current details.

## Requirements
- JDK 21
- Maven 3.9+
- Apache Tomcat 10.1+
- Eclipse IDE (optional)

## Import and run in Eclipse
1. Extract the ZIP.
2. Choose **File > Import > Existing Maven Projects** and select the extracted folder.
3. Wait for Maven dependencies to download.
4. Run **Maven > Update Project** if Eclipse shows dependency errors.
5. Run `mvn clean test`, then `mvn clean package`.
6. Deploy `target/ap-temple-directory.war` to Tomcat 10.1+.
7. Open `http://localhost:8080/ap-temple-directory/`.

## Terminal commands
```bash
mvn clean test
mvn clean package
```

## Features
- Ten curated Andhra Pradesh temple profiles
- Temple name, deity, district, locality and address/location
- Brief history and significance
- Highlights and visitor information notes
- Official/government reference links for further reading
- Search by temple, deity, district or description
- Filter by district
- Google Maps directions link for each location
- Responsive government-portal-inspired interface

## Data and limitations
Temple records are seeded in `TempleDirectory.java` and held in a Java `List`. There is no database and no admin CRUD screen in this read-only directory. The data is part of the application and changes require editing the Java source and rebuilding the WAR. Timings, festivals, darshan availability, contact numbers and booking details can change; this demo deliberately links to official sources instead of presenting unverified live information.

## Structure
```text
ap-temple-directory/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/practice/temples/
    │   │   ├── model/Temple.java
    │   │   ├── service/TempleDirectory.java
    │   │   └── web/TempleServlet.java
    │   └── webapp/
    │       ├── index.jsp
    │       ├── assets/style.css
    │       └── WEB-INF/views/temples.jsp
    └── test/java/com/practice/temples/service/TempleDirectoryTest.java
```
