# AGENTS.md

## Project overview

This project implements an MCP server providing access to IBM Rhapsody models through the Rhapsody Java API.

## Technical constraints

- Maintain Java 8 compatibility.
- Maintain compatibility with IBM Rhapsody 8.4.
- Use Maven for dependency management and builds.
- Use Jackson for JSON serialization and deserialization.
- Do not introduce dependencies that require Java 9 or later.
- Preserve compatibility with the existing Rhapsody Java API.

## Architecture

- Separate MCP protocol handling from Rhapsody-specific functionality.
- Separate tool definitions from tool implementations.
- Prefer generic solutions over element-specific implementations.
- Use DTOs to expose model elements.
- Use GUIDs to identify Rhapsody model elements.
- Reuse existing infrastructure and utility classes.

## Model modifications

- Modify only explicitly requested properties of model elements.
- Preserve all unspecified properties.
- Validate modification requests before applying changes.
- Avoid unintended modifications to the Rhapsody model.
- Return meaningful error messages when modifications fail.

## Development workflow

- Analyze the existing implementation before introducing new functionality.
- Prefer minimal, targeted changes.
- Preserve existing public interfaces unless explicitly requested otherwise.
- Follow the existing naming and coding conventions.
- Add tests for new functionality where practical.
- Compile and test the project after modifications.
- Do not commit changes automatically.

## Documentation

- Write source code comments and technical documentation in English.
- Document newly introduced MCP tools, including their request and response schemas.
