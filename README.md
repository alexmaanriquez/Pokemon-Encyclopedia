# Pokémon Encyclopedia & Discovery

## Overview

Pokémon Encyclopedia & Discovery is a Java console application that retrieves Pokémon information using the [PokéAPI](https://pokeapi.co/).

The program allows users to search for Pokémon, view their information and base statistics, and compare two Pokémon.

This project demonstrates the use of Java, HTTP requests, JSON data, and methods to retrieve and process information from an external API.

## Features

- Search for Pokémon by name or Pokédex ID.
- Retrieve Pokémon information from the PokéAPI.
- Display Pokémon height, weight, types, abilities, and base stats.
- Compare two Pokémon using their base stat totals.
- Display results through an interactive console menu.

## Technologies Used

- Java 17
- PokéAPI
- HTTP Client
- org.json library
- JSON data processing

## Requirements

- Java 17 or later
- Internet connection
- Included JSON library (`lib/json-20250517.jar`)

## How to Run

Compile the program:

```bash
javac -cp ".:lib/json-20250517.jar" PokemonExplorer.java
```

Run the program:

```bash
java -cp ".:lib/json-20250517.jar" PokemonExplorer
```

## API

This project uses the PokéAPI to retrieve Pokémon data.

Website: https://pokeapi.co/
