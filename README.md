# Razino Game — بیرون ماجرا

A ground-up Android rebuild of the Persian party game «بیرون ماجرا».

## Product direction
- Native Android application using Kotlin and Jetpack Compose.
- Persian-first, RTL interface.
- Visual language: deep midnight navy, layered purple surfaces, neon-violet borders and glows, restrained gold accents, atmospheric moonlit/night artwork.
- Rebuild every screen and component from scratch. Do not port the previous interface or apply theme-only overrides.

## Core game requirements
- 3–10 players.
- Secret-word party game with one or two outsiders; optional teammate mode.
- Optional Madman role with configurable score reward (default 3).
- Category selection and custom categories.
- Private role/word reveal, timed rounds, voting, round results and scoring.
- Saved games and resume.
- Scoreboard and winner screen.
- Moderator PIN and management: void round without points, remove players, add/edit players, cancel game.
- Removed players remain at the bottom of the scoreboard with a red removed status.
- Player changes invalidate the current round before continuing.
- Persistent game state and roster.

## Design reference
The supplied reference collage is the source of truth for the visual direction and screen composition:
- Home screen with moonlit character silhouettes, title, primary start action, saved games, and secondary shortcuts.
- Gameplay screen with round/player/timer header, active-player panel, mystery card, and bottom controls.
- Moderator PIN dialog and management panel.
- Multi-select player removal dialog.
- Scoreboard with removed players at the bottom.
- Victory screen with trophy, winner name, and return action.

## Engineering principles
- Separate game rules/state from UI.
- Use explicit state models and predictable round transitions.
- Keep UI components reusable and accessible.
- Add tests for game rules and scoring.
- Build APKs through GitHub Actions; do not claim device testing unless performed on a physical device.
