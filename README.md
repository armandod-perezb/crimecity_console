# Crime City: console interface

A console interface for **Crime City**, a text adventure game in Java.

This repository contains only the user interface. The game logic lives in a separate library, [crimecity_logic](https://github.com/armandod-perezb/crimecity_logic), which Maven downloads as a dependency. The interface reads the player's commands, sends them to the logic and prints the text it gets back.

## The story

It is midnight in Crime City. You are a police officer, and in this city some people have magic powers.

The phone rings in the middle of the night: your sister has been kidnapped by a trafficker who is also a sorcerer. He is keeping her at the top of a tower, behind an old warehouse. At sunrise he will leave the city with her.

You have until 6 a.m. to find her. Every action takes time, so choose your moves carefully.

## Requirements

- Git
- Java Development Kit (JDK), version 17 or later
- Apache Maven
- A GitHub account, to download the game logic from GitHub Packages

To check your Java and Maven versions:

```
mvn -version
```

## Installation

### 1. Clone the repository

```
git clone https://github.com/armandod-perezb/crimecity_console.git
cd crimecity_console
```

If the folder you get has no `pom.xml` at its root, go into the subfolder that has it.

### 2. Give Maven access to GitHub Packages

The `crimecity` library (version 1.0) is published on GitHub Packages, which asks for authentication.

Create a [personal access token (classic)](https://github.com/settings/tokens) with the `read:packages` scope. Then add it to your Maven settings file: `~/.m2/settings.xml`, or `%USERPROFILE%\.m2\settings.xml` on Windows.

```xml
<settings>
  <servers>
    <server>
      <id>github</id>
      <username>YOUR_GITHUB_USERNAME</username>
      <password>YOUR_TOKEN</password>
    </server>
  </servers>
</settings>
```

The `id` must be `github`, the same as the repository declared in `pom.xml`. Keep this file outside the project and never commit your token.

## Run the game

From the folder with `pom.xml`:

```
mvn compile exec:java
```

The game shows the introduction and the starting place, then waits for your commands at the `>` prompt:

```
The phone rings in the middle of the night...
Your sister has been kidnapped. Find her before sunrise!
== home ==
Your apartment. The phone has just rung: your sister has been kidnapped.
Items: detect scroll
Exits: street

>
```

To leave, type `quit`. Closing the input also quits the game (`Ctrl+Z` then `Enter` on Windows, `Ctrl+D` on Linux and macOS).

## How to play

Commands work in upper or lower case.

Each place shows its description, its items, its characters and its exits. Use the name of an exit to move, and the full name of an item or a character to interact with it:

```
take detect scroll
use detect scroll
go street
```

Some tips:

- `USE` and `DROP` work on items in your backpack, so `TAKE` an item first. The backpack holds 5 items.
- Using a scroll teaches you its spell. Using a potion restores health or mana.
- You do not need to use a key: keep it in your backpack to open its door.
- While an enemy is alive, you cannot take items there, and you can only go back the way you came.
- `HELP` shows the commands, and `STATUS` shows how much time you have left.

## Commands

The game starts with 360 minutes before sunrise. Each command takes some time. A command that fails takes no time.

| Command | What it does | Time |
| --- | --- | --- |
| `GO <place>` | Go to another place (for the tower: `GO tower <code>`) | 20 min |
| `ATTACK <enemy> [WITH <spell>]` | Attack an enemy, with or without a spell | 10 min |
| `CAST <spell>` | Cast a spell you have learned | 10 min |
| `TALK <character>` | Talk to someone | 5 min |
| `USE <item>` | Use an item | 5 min |
| `TAKE <item>` | Put an item in your backpack | 2 min |
| `DROP <item>` | Leave an item here | 2 min |
| `LOOK` | Describe the place | 2 min |
| `LOOK <name>` | Examine an item or a character | 2 min |
| `STATUS` | Show your health, mana, remaining time and backpack | 0 min |
| `HELP` | Show the commands | 0 min |
| `QUIT` | Quit the game | 0 min |

## The places

| Place | Description |
| --- | --- |
| home | Your apartment, where the game starts. There is a scroll that teaches the Detect spell. |
| street | A dark street that leads to all the other places. |
| police | Your police station. Your colleague and the team are searching on their side. |
| bar | Your informant is waiting here. There is also an attack scroll and a mana potion. |
| alley | A thug keeps the key of the warehouse. |
| warehouse | Locked with a key. A guard can stun you. There is a health potion, a healing scroll and a hidden note. |
| tower | Locked with a code. The sorcerer keeps your sister here. |

## The characters

- **Hero (magician):** a police officer who can learn spells.
- **Colleague:** searches with the team and comes as backup at the end.
- **Informant:** a criminal who works with the police. He gives you the code of the tower.
- **Thug:** an enemy who keeps the warehouse key.
- **Guard:** an enemy who can stun you.
- **Sorcerer (trafficker):** the kidnapper. He uses dark magic to fight.
- **Sister:** the person you must rescue.

## How to win

Defeat the sorcerer at the top of the tower and stay with your sister. You call your colleagues, the police arrive and the sorcerer is arrested.

## How to lose

- You have no health left.
- The sun rises before you rescue your sister.

## Project structure

```
.
├── pom.xml
└── src
    ├── main/java/crimecity_console
    │   ├── App.java         Entry point: creates the game and the interface
    │   └── ConsoleUI.java   Main loop: reads commands and prints the answers
    └── test/java/crimecity_console
        └── AppTest.java     Placeholder test
```

## How the interface uses the logic

`ConsoleUI` only needs the `Game` class and the `GameState` enum (`crimecity.game`):

- `getIntro()` returns the introduction and the description of the starting place.
- `processTurn(input)` plays one command and returns the text to display.
- `getState()` tells whether the game is still `RUNNING`. The loop stops when it is not.
- `quit()` ends the game when the input is closed.

## Tests

```
mvn test
```

The tests of this repository use JUnit 4. For now there is only a placeholder test. The tests of the game rules are in [crimecity_logic](https://github.com/armandod-perezb/crimecity_logic).
