# NoteBuddy – AI Study Assistant

NoteBuddy is an AI-powered study assistant built using **Java, Spring Boot, and Ollama**.  
It is designed to help students generate study notes, summarize content, and improve their learning workflow using local AI capabilities.

## Features

- Spring Boot based backend
- Maven project structure
- Ready for AI integration using Ollama
- Web MVC support
- Static and template folder support for future frontend pages
- Scalable structure for adding note generation, summaries, and study tools

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Build Tool | Maven |
| AI Integration | Ollama |
| Web Layer | Spring Web MVC |
| Testing | Spring Boot Test |

## Project Structure

```text
NoteBuddy-AI-Study-Assistant/
 ├── src/
 │   ├── main/
 │   │   ├── java/com/notebuddy/
 │   │   │   └── NotebuddyApplication.java
 │   │   └── resources/
 │   │       ├── static/
 │   │       ├── templates/
 │   │       └── application.properties
 │   │
 │   └── test/
 │       └── java/com/notebuddy/
 │           └── NotebuddyApplicationTests.java
 │
 ├── pom.xml
 ├── mvnw
 ├── mvnw.cmd
 ├── HELP.md
 ├── README.md
 └── .gitignore
