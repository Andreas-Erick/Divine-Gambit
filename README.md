<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/brand/logo-dark.png">
    <img src="docs/brand/logo-light.png" width="296" alt="Divine Gambit: the app icon, a pawn shaped like an hourglass, gold above and burning below, under a halo">
  </picture>
</p>

# Divine Gambit (Android)

[![CI](https://github.com/Andreas-Erick/Divine-Gambit/actions/workflows/ci.yml/badge.svg)](https://github.com/Andreas-Erick/Divine-Gambit/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-e8c77a.svg)](LICENSE)
[![Android 7.0+](https://img.shields.io/badge/Android-7.0%2B%20(API%2024)-2fa79a.svg)](app/build.gradle.kts)
[![Kotlin & Compose](https://img.shields.io/badge/Kotlin%202.4-Jetpack%20Compose-6e7fa6.svg)](gradle/libs.versions.toml)

Chess with time travel and parallel timelines, for Android phones and tablets. Send a knight two
turns into the past and the timeline splits; play both futures at once; protect your kings in the
present *and* the past. Play the computer, a friend on the same device, or a friend on their own,
anywhere. And
if you dare, play with the Inferno, where taken pieces can be won back.

**[Download the latest APK](https://github.com/Andreas-Erick/Divine-Gambit/releases/latest)**

Inspired by *5D Chess With Multiverse Time Travel*. This is an independent fan project. It is not
affiliated with or endorsed by the original game's developers, and it uses none of the original
game's code or assets.

<p align="center">
  <img src="docs/screenshots/menu.png" width="250" alt="Main menu: Divine Gambit under the rings of the heavens, a teal timeline branching below the card and a red warmth rising from the bottom, with Singleplayer in gold, Multiplayer and Puzzles">
  <img src="docs/screenshots/time-travel.png" width="250" alt="A knight's jump one turn back in time, drawn as an arrow into the past of timeline 0, which branches timeline +1; White can now submit">
  <img src="docs/screenshots/overview.png" width="250" alt="Overview of a game with three timelines, -1, 0 and +1, after Black's knight answered with a jump of its own">
</p>

## Contents

* [Features](#features)
* [Installing](#installing)
* [On a tablet](#on-a-tablet)
* [How to play](#how-to-play)
* [Playing a friend online](#playing-a-friend-online)
* [AI opponent](#ai-opponent)
* [The Inferno](#the-inferno)
* [Variants](#variants)
* [Puzzles](#puzzles)
* [How the rules are checked](#how-the-rules-are-checked)
* [Architecture](#architecture)
* [Building](#building)
* [Known simplifications](#known-simplifications)
* [License](#license)

## Features

* **The whole multiverse on one canvas.** Every board of every timeline, laid out like a board
  game on a night-blue table: teal ribbons carry each timeline forward, a lighter column marks the
  present, and the boards you can play sit on raised cards.
* **Built for finding your way.** Pinch, drag and fling around freely; tap a timeline to frame it,
  tap a distant board to zoom in on it, or jump to the whole multiverse or back to the present with
  one button. Chips on the screen's edge name the timelines that are out of view, and turn gold
  when you still have to move there.
* **Full four-dimensional movement** for every piece, including castling, en passant, double steps
  across timelines and promotion, plus five fairy-piece variants.
* **Several ways to play:** against the computer as either side, **pass and play** on one device,
  **online with a friend** (send them a link, and the game opens on their phone or tablet with both
  your names on it), or against an **AI opponent**: Gemini, a model on your computer, or one running
  on your device.
* **Choose the size of the multiverse:** each player may create up to 1 to 8 timelines, or as many
  as they like.
* **Six puzzles** that teach the core ideas, each checked by an exhaustive solver, **new puzzles
  generated on your phone** once you've solved them all, and **puzzles designed by your AI**, checked
  the same way.
* **The Inferno**, an optional rule: taken pieces go to the Inferno, and you win them back by
  solving puzzles there while the game goes on.
* **Phones and tablets, held either way.** On a tablet held sideways the menu sits beside its
  title and the turn controls move to the corner under your thumb; a keyboard, mouse or trackpad
  works too.
* **Nothing gets lost:** your game is saved as you play, **Continue game** picks it up after the app
  is closed, and an online game waits for both of you to come back.

## Installing

1. On your phone or tablet (Android 7.0 or newer), open the
   [latest release](https://github.com/Andreas-Erick/Divine-Gambit/releases/latest) and download the
   `.apk` file.
2. Open it, and allow installing from your browser or file manager when Android asks.

A new version installs over the old one and keeps your saved game, solved puzzles and online games.
Online play needs an internet connection; everything else works offline.

## On a tablet

<p align="center">
  <img src="docs/screenshots/tablet-menu.png" width="400" alt="The menu on a tablet held sideways: Divine Gambit under the rings of the heavens on the left, the menu card with Singleplayer in gold on the right, a teal timeline branching beneath both">
  <img src="docs/screenshots/tablet-game.png" width="400" alt="Puzzle Crossing over on a tablet held sideways: two timelines of five boards each, the two present boards ringed in gold, and the turn card in the bottom right corner">
</p>
<p align="center">
  <img src="docs/screenshots/tablet-inferno.png" width="400" alt="The Inferno on a tablet held sideways: boards of ash and brick over glowing ridges, a row of flames along the bottom, the clock and the waiting pawn beside the title, and the trial card in the bottom right corner">
  <img src="docs/screenshots/tablet-puzzles.png" width="400" alt="The puzzle list on a tablet held sideways: six puzzles in three columns, with the New puzzles and Puzzles by AI cards side by side beneath them">
</p>

The game fits a tablet held either way. Held sideways, the menu's card stands beside the title so
every page fits, the card with **End turn** sits in the bottom corner under your right thumb
instead of over the board, and the puzzles spread over three columns (two when held upright).
Turning the tablet mid-game, or resizing the app beside another, keeps the board where you were
looking.

With a keyboard, **Enter** ends your turn, **Ctrl+Z** takes back a move, **P** returns to the
present, **Esc** puts a piece down, the arrows pan and **+** and **-** zoom; a gold ring shows which
button Tab has reached. With a mouse, the wheel zooms around the pointer, and a sideways swipe on a
trackpad (or Shift and the wheel) pans.

## How to play

<p align="center">
  <img src="docs/screenshots/present.png" width="250" alt="The present: the first board of timeline +1, waiting for Black's move">
  <img src="docs/screenshots/puzzles.png" width="250" alt="The puzzle list with board previews">
  <img src="docs/screenshots/puzzle.png" width="250" alt="Puzzle 'Crossing over': two timelines, both boards ringed in gold">
</p>

* Each **row is a timeline**. L0 is the original; White's new timelines are numbered +1, +2… and
  drawn below, Black's −1, −2… above. Each **column is a half-move**, advancing to the right.
* Tap one of your pieces on a raised board, then tap a green destination. Destinations can be on
  other boards: in the past, or on other timelines.
* Pieces move through four dimensions: file, rank, **time** (one step = one full turn) and
  **timeline**.
  * Rook: any distance along exactly one dimension.
  * Bishop: the same distance along exactly two dimensions.
  * Queen: the same distance along any number of dimensions. King: one step that way.
  * Knight: two along one dimension and one along another.
  * Pawn: one rank forward, or one timeline toward the opponent (up the screen for White, down for
    Black); an unmoved pawn may take a double step either way; captures diagonally on the board or
    one timeline forward plus one turn back or ahead; en passant and promotion (to a queen) on the
    board.
  * Sliding pieces can't pass through boards that don't exist.
* Moving to the **latest board of another timeline** continues that timeline, so one move plays
  two boards. Moving to an **earlier board** creates a new timeline branching from it.
* **Timeline limit:** when starting a game, choose how many timelines each player may create: 1 to
  8 (4 is recommended), or Unlimited. Once a player has created that many, they can't branch any
  more, so moves into the past, including attacks on a king's past, are no longer possible for
  them. A limit keeps the multiverse small enough for the game to reliably tell whether a position
  is checkmate.
* A player may have at most **one more active timeline** than the opponent. Extra timelines are
  dimmed: they can still be played, but they don't hold back the present. A **teal arrow** at
  the end of the present means your next new timeline would be active.
* **The present** is the earliest end of any active timeline. On your turn you must move on every
  board in the present (gold ring), may move on your other raised boards, then tap **End turn**.
  Branching a new active timeline into the past pulls the present back with it, which can end your
  obligation to play the other present boards.
* You can't submit a turn that lets the opponent capture any of your royal pieces (kings, or royal
  queens in that variant), including those on past boards. Red arrows show the threats, and a red
  **!** marks each timeline whose advancement would let a king be captured. If no sequence of moves
  can shift the present without leaving a king attacked, it's checkmate when a king is threatened
  and stalemate otherwise. After the game, you can still try the loser's moves to see why every
  turn fails.
* While a piece is selected, the boards it can't land on (the opponent's, half a turn out of step)
  are faded.

**How to play** in the app's menu has these rules too, and explains every button.

### Reading the boards

<p align="center">
  <img src="docs/screenshots/legend.png" width="250" alt="Reading the boards in How to play: small drawings of a gold-ringed board, a thin-ringed board, White's and Black's frames and a faded board, each with its meaning">
</p>

Along each timeline, boards take turns: one where White moves, then one where Black moves. A
board's frame shows whose it is, and your pieces can only land on boards with your own frame
colour.

| What you see | What it means |
| --- | --- |
| Raised card, gold ring | Your turn on this board, and you must move here before you can submit. |
| Raised card, thin ring | Your turn on this board; you may move here, but don't have to. |
| Pale frame | White moves on this board. Flat boards are the past, or wait for the other player. |
| Near-black frame | Black moves on this board. |
| Faded board | While a piece is selected: a board it can't land on (your opponent's). Otherwise: a board on an inactive timeline. |
| Teal squares | The selected piece, and where it can go: a dot for a move, a ring for a capture. They can be on other boards, in the past or on other timelines. |
| Yellow squares | Where the last turn's moves started and ended. |
| Lavender squares and arrow | A move through time or across timelines. |
| Red squares and arrow, red **!** | A king that could be captured, the attacker, and the timeline the attack comes from. |
| Gold or red timeline label | You still have to move on that timeline (gold), or a king is in danger there (red). |

How to play in the app shows each of these with a small drawing.

### Finding your way around

| Gesture | What it does |
| --- | --- |
| Drag, fling, pinch | Pan and zoom anywhere. |
| Tap a timeline's ribbon or the space around its boards | Frame that timeline. |
| Tap a timeline chip on the left edge | Frame that timeline (gold: you still have to move there). |
| Tap a board that's too small to play on | Zoom in on it. |
| Corners button (top right) | Show the whole multiverse. |
| **Present** | Back to the boards you have to play. |
| Row-of-boards button | **History view**: only the selected piece's timeline, through time, with your opponent's boards hidden and the gaps they leave closed up, so each column is one full turn. |
| Column-of-boards button | **Parallel view**: only the selected piece's moment, across every timeline. |
| Hold any round button | Show what it does. |

Without a piece selected, the History and Parallel views use the first board you have to play.

## Playing a friend online

<p align="center">
  <img src="docs/screenshots/online-invite.png" width="250" alt="Invite a friend: a game code, the link to send, and Share and Copy buttons">
  <img src="docs/screenshots/online-join.png" width="250" alt="Maria invites you to play: the friend's side and settings, and a field for their name">
  <img src="docs/screenshots/online-game.png" width="250" alt="An online game between Andreas and Maria after a knight's jump back in time, waiting for Maria's turn">
</p>

1. In the menu, open **Multiplayer**, choose the variant and timeline limit, tap **Invite a friend**, enter your name and
   pick your side.
2. **Share** the link with your friend (or tell them the code).
3. When they open the link, the app opens on their phone and shows who's inviting them. They
   enter their name, and the game begins. If the link opens in a browser instead (for example
   inside another app), the page there offers to open the app or download it, and they can always
   choose **Join a friend** and type the code.

Your names are shown to each other during the game. You don't need to stay in the app: either of
you can leave or close it, and **Continue game with a friend** in the menu picks the game up again.
Its **×** forgets the game on this phone, for an invitation you never sent; your friend isn't told,
so to end a game you've both played, resign in it instead.
Turns made meanwhile arrive when you're back, and a turn sent while the connection is down goes
through once it's restored. **Undo** only takes back moves you haven't submitted yet.

The link works like a key to the free seat, so send it only to the friend you want to play:
whoever opens it first plays.

**What's sent where.** Online games go through a small relay on Cloudflare (`relay/` in this
repository). It keeps each game's settings, turns and the two names you gave, and forgets the game
30 days after anything last happened in it. There are no accounts and nothing else about you is
kept. Both apps check every move against the rules, so a modified app can't play an illegal move or
claim a checkmate that isn't one.

## AI opponent

<p align="center">
  <img src="docs/screenshots/ai-settings.png" width="250" alt="AI opponent settings: Off, Gemini, a model on your computer or a model on this phone, with Qwen3 0.6B downloaded and chosen">
  <img src="docs/screenshots/ai-game.png" width="250" alt="A game against Deepseek 14B, which comments on its move: Opening up the kingside with a pawn storm! Prepare for the fianchetto!">
  <img src="docs/screenshots/ai-puzzles.png" width="250" alt="The puzzle list's Puzzles by AI card, with an optional theme and a button to ask Qwen3 0.6B for a puzzle">
</p>

**AI opponent** (at the bottom of the menu) connects a language model, in one of three ways:

* **Gemini.** You need a free API key from
  [Google AI Studio](https://aistudio.google.com/apikey). The app suggests the newest "Flash"
  model. The key is stored encrypted with a key that never leaves the phone. Positions are sent to
  Google.
* **A model on your computer.** You need [LM Studio](https://lmstudio.ai) or
  [Ollama](https://ollama.com), serving on your network (in LM Studio: Developer › start the
  server, and turn on *Serve on Local Network*; for Ollama, `OLLAMA_HOST=0.0.0.0`). Enter the
  computer's address, e.g. `http://192.168.1.20:1234`, and pick a model. Android asks once to allow
  access to your local network.
* **A model on this phone.** A download: Gemma 4 E2B (2.6 GB, plays and designs best) or Qwen3
  0.6B (613 MB, quick but weak). It runs offline with Google's LiteRT-LM, and needs a 64-bit phone
  and plenty of free memory.

Then choose it as the **Opponent** under **Singleplayer** in the menu. The engine finds the most promising legal turns and
the model picks one of them, with a sentence about it, so it never breaks the rules; whether it
plays well is up to the model. If it fails to answer, or takes too long, the engine plays its
favourite turn and says so.

Under **Puzzles**, *Ask … for a puzzle* has the model compose a "White to move and checkmate in one
turn" puzzle, optionally on a theme you give. It writes the pieces, a short history of turns and its
solution as text; the engine replays the history and checks that White then has one or two mating
turns, and if not, tells the model exactly what's wrong (an illegal move and where the piece could
go, Black's escape from its solution, too many solutions) for up to four attempts. If none works
out, the engine generates a puzzle and the model names it and writes the hint. Either way, every
puzzle really is mate in one turn.

In testing, a 14B model on a computer could follow the format but rarely produced a working mate,
so most of its puzzles were the engine's with its titles and hints; larger models such as Gemini
are better at it.

## The Inferno

<p align="center">
  <img src="docs/screenshots/inferno-board.png" width="250" alt="A pass and play game with the Inferno: Black's pawn has been taken, and the Inferno row under the board shows it with 0 of 1 trials and a Descend button">
  <img src="docs/screenshots/inferno.png" width="250" alt="The Inferno: two boards of ash and brick over glowing ridges of rock and drifting smoke, the title glowing like a coal, a clock at 1:27 and the pawn waiting for its trial">
</p>

Switch on **Inferno** under **Singleplayer** or **Multiplayer** in the menu before starting a game:
against the computer or an AI, pass and play, or with a friend online. A piece that's taken then
goes to the Inferno, and its owner can win it back:

* Tap **Descend** under the board. With more than one piece taken, a singed scroll unrolls by
  candlelight first and asks *whose soul will you seek?*: choose the piece your trials will free.
  Then a ring of fire burns open while the board sinks into the dark, and you're in the Inferno: an
  abyss of smouldering rock, ridge behind ridge, with your taken pieces along the top.
* Each piece needs **trials**, puzzles to checkmate in one turn: a pawn one, a knight or bishop two,
  a rook three, a queen four. Tap another of your pieces at the top to switch; each keeps the trials
  it has passed. The trials are
  generated on your phone as you play (the puzzle list fills in until the first are ready);
  **Another** sets one aside.
* A piece that has passed its trials **returns at the start of your turn** (straight away if it's
  your turn and you haven't moved yet), on a square near home where the opponent couldn't take it
  if you passed and from which it doesn't attack a king. It's marked in ember on the board.
* The game goes on meanwhile. While it's your turn on the board you have **90 seconds** in the
  Inferno per turn; then you're sent back to play, and can return after your turn. While the
  computer, the AI or your friend thinks, the clock stops, so that time is free.
* If your opponent moves while you're in the Inferno you're told it's your turn, and if the game
  ends you're told how, and taken back to the board.

The Inferno is saved with the game. Online, each of you has your own Inferno and solves your own
trials; when a piece returns, your friend's phone places it on the same square and tells them. Both
of you need version 1.6.0 or newer for a game with the Inferno.

## Variants

Pick a variant under **Singleplayer** or **Multiplayer** in the menu before starting a game. Fairy pieces are drawn as discs with their
letter: S, U, D, W, Y or C.

| Variant | Setup |
| --- | --- |
| Standard | The usual pieces. |
| Princesses | Queens become princesses (**S**): any distance along one or two dimensions. |
| Unicorns | Bishops become unicorns (**U**): equal distance along exactly three dimensions. |
| Brawns | Pawns become brawns (**W**): pawns that can capture one step along any diagonal that includes a forward step (rank or timeline) and no backward one. |
| Royal Queens | The queen becomes a royal queen (**Y**): it moves like a queen but is royal, so it must be protected like a king. The king becomes a common king (**C**): it moves like a king but may be attacked or captured. |
| Menagerie | Unicorn, princess, dragon (**D**, equal distance along all four dimensions) and brawns. |

Unicorns and dragons can never move on their own board, so they wake up once there is history to
travel through.

## Puzzles

<p align="center">
  <img src="docs/screenshots/solved.png" width="250" alt="Puzzle solved dialog over the checkmated position of Crossing over">
</p>

**Puzzles** in the menu opens six "White to checkmate in one turn" puzzles that teach the core
ideas: attacking a king's past, which it can't step away from, with a rook, bishop and knight;
protecting the attacker; one move that plays two timelines; and a unicorn. The positions are
original, and built by replaying a short history so every board in them is consistent. Each has a
hint, a restart button and a reveal-solution option; a wrong answer is taken back with an example
of how Black escapes, and solved puzzles are remembered on the device.

Once all six are solved, **Generate a puzzle** makes new ones on the phone, usually within a
second or two: several attempts run at once, one on each of the phone's fast cores, and the first
puzzle found is kept. It builds a sparse position, plays a few random turns of history (sometimes sending a
piece back in time), and keeps the first position where White has a mate with only one or two
solutions, preferring mates through time or across timelines. Generated puzzles are kept on the
device.

The puzzles are defined in `engine/.../Puzzles.kt`. `PuzzlesTest` checks that each stated solution
is mate and that the exhaustive `PuzzleSolver` finds at most two mating turns, so new puzzles can
be added safely.

## How the rules are checked

A turn in this game can be several moves on several boards, and the order matters: a piece sent to
another present board continues that timeline if the board hasn't been played yet, but branches a
new timeline from it if it has. Checkmate, the computer player and the puzzle checker all share one
turn search (`TurnWalker` in `engine/.../TurnSearch.kt`) that tries the present boards in every
order, allows extra moves on other boards at any point, and explores each position reached by
different orders only once. It also abandons any partial turn that already leaves a royal piece
capturable: within a turn, moves can only add threats, never remove them, because a threat comes
from a board the opponent can play (which this turn can't touch) against a board that already
exists (which can't change), and new boards only ever extend a line of attack. The same reasoning
makes checking quick: after a move, a new threat must start on a board the move added, or pass
through or land on one, so only those lines are looked at, not the whole multiverse.
`IncrementalCheckTest` compares this with the full check on over a hundred thousand positions.

To decide whether a player has any legal turn at all, the search skips moves on other boards that
can't help (one that neither branches nor leaves behind a board another move lands on), and in a
second, thorough pass carries the moves found losing down the search instead of re-checking them.
When the player can't branch (at the timeline limit), move order no longer matters, and a
constraint solver finds a move for each present board, most constrained board first. The check
after each turn gets up to three seconds.

The computer looks two turns ahead: it scores its candidate turns, then checks the opponent's
replies to the most promising ones, takes any checkmate it finds, and avoids turns that allow one.
It checks the replies to several turns at once, one on each of the phone's fast cores, and thinks
for about two seconds at most.

An AI opponent's turn is checked like any other: the model only chooses a number from a list of
legal turns (`AiText` and `ComputerPlayer.shortlist`), and puzzles it designs go through
`PuzzleDrafts`, which replays and solves them before they're kept.

In an online game, each turn is replayed on both phones from the same list of moves, kept in order
by the relay. The phone that submits a turn judges whether it ends the game, and the other phone
searches the position again before accepting a checkmate or stalemate.

The engine's tests (`./gradlew :engine:test`) cover movement in all four dimensions, branching and
jumping, active and inactive timelines, the present moving back, checks through time against kings
in the past, escapes that only exist when the boards are played in a particular order, castling,
en passant, promotion, the fairy pieces, every puzzle, the session and undo logic, the computer
player, boundary/fuzz invariants, and online games: replaying them, and refusing moves a player
isn't allowed to send.

## Architecture

```mermaid
flowchart TD
    UI["Screens and MultiverseView<br>(Compose)"]
    VM["GameViewModel<br>(files, threads)"]
    AI["Opponent, LanguageModel<br>(Gemini, LAN, LiteRT-LM)"]
    RC["RelayClient<br>(OkHttp WebSocket)"]
    EN[":engine<br>rules, search, puzzles,<br>sessions, online events"]
    DO["relay/<br>Durable Object per game"]

    UI --> VM
    VM --> EN
    VM --> AI
    AI --> EN
    VM --> RC
    RC <--> DO
```

* **`:engine`** is plain Kotlin on the JVM, with no Android dependencies. Every rule is there:
  boards and timelines, move generation, the turn search, check and checkmate, the computer
  player, puzzles, sessions and undo, Inferno progress, and online events. Its states are
  immutable, so undo, replays and parallel search share them safely.
* **`:app`** draws the multiverse, keeps games on the device, runs searches off the main thread,
  and connects the engine to the relay and to language models. It depends on `:engine`, never the
  other way round.
* **`relay/`** keeps each online game's events in order and stamps who sent them. It doesn't know
  chess.

* **Goals:** rules that are right in every position, including ones nobody would set up by hand;
  play that works offline; online play with no accounts, on Cloudflare's free plan.
* **Non-goals:** a strong engine (it's a sparring partner), rules checked on a server, accounts or
  rankings.

### Design decisions

| Decision | Trade-off | ADR |
| --- | --- | --- |
| The rules live in a plain JVM module | `GameViewModel` isn't unit-tested | [2](docs/adr/0002-the-rules-live-in-a-plain-jvm-module.md) |
| The relay orders events; the phones check them | A cheater can spoil a game, not win it | [3](docs/adr/0003-the-relay-orders-events-and-the-phones-check-them.md) |
| Models choose from the engine's turns | An AI plays no better than the shortlist | [4](docs/adr/0004-language-models-choose-from-the-engines-turns.md) |
| Inferno progress is kept beside the game | Saved and synced on its own | [1](docs/adr/0001-inferno-progress-belongs-to-the-device.md) |

**Adding an AI provider** doesn't touch the game: implement `LanguageModel`
(`app/.../ai/LanguageModel.kt`), add an `AiProvider` and return the model from `AiStore.model`, and
give it its fields in `AiSettingsScreen`. `Opponent` and the engine's shortlist do the rest, so a
new provider can't break the rules either.

## Building

### Quickstart (CLI)

* **Prerequisites:** JDK 17+ (or the Java runtime bundled with Android Studio), Android SDK
  (API 37), and Node.js 20+ (optional, for the `relay/` worker).

```bash
# Everything CI runs for the app: the engine's tests,
# the app's unit tests and lint, and a debug APK
./gradlew verify

# Only the rules (quick, no Android SDK needed)
./gradlew :engine:test

# The relay's tests
npm --prefix relay test
```

### Android Studio

1. Open the repository root in a current **Android Studio** and let Gradle sync.
   It uses AGP 9.2, Kotlin 2.4 and Jetpack Compose, with Gradle 9.4.1 through the wrapper
   (which runs on the Java 25 runtime bundled with current Android Studio).
2. Run the `app` configuration on a device or emulator (Android 7.0 / API 24 or newer).

Release builds (`./gradlew :app:assembleRelease`) are minified, and signed if a
`keystore.properties` file in the repository root names a keystore (`storeFile`, `storePassword`,
`keyAlias`, `keyPassword`). That file and the keystore are kept out of git.

Online games go through the relay in `relay/`, a Cloudflare Worker; its address is `relay.url` in
`gradle.properties`, and a build without one leaves out online play. To run your own relay, or one
on your computer for debug builds, see [relay/README.md](relay/README.md).

| Path | What it contains |
| --- | --- |
| `engine/` | Game rules: multiverse state, move generation, turn search, check and checkmate, computer player, variants, puzzles, session and undo logic, Inferno trial progress, and online game events and their delivery. Unit-tested. |
| `app/` | Android app: Compose UI that draws the multiverse, handles navigation and taps, runs the computer on a background thread, connects online games to the relay, and talks to language models (Gemini, LM Studio/Ollama, or LiteRT-LM on the phone). |
| `docs/adr/` | Architecture decision records: what was decided, and why. |
| `docs/icon/` | The scripts that draw the launcher icon and the logos. |
| `docs/brand/` | The icon, the logo at the top of this README, and the card GitHub shows when the repository is shared. |
| `relay/` | Cloudflare Worker that online games meet through: it keeps each game's turns in order and passes them between the two phones. |
| `docs/screenshots/` | The screenshots in this README. |

## Known simplifications

* After each turn, a search of up to three seconds checks whether the next player has a legal turn,
  allowing at most one extra move on a non-present board (two when checking puzzles). With the
  default timeline limit it decided every position in our test games; with more timelines it can
  occasionally run out first. The game then continues, and **⋮ › Stuck? Check for a legal turn** searches every
  turn, as long as it takes, to end the game or show a legal first move. A computer that can't
  find a turn resigns rather than being declared mated.
* Castling only checks whether the king's squares are attacked on its own board, not by pieces
  elsewhere in the multiverse.
* Pawns always promote to a queen.
* The computer looks only two turns ahead and judges positions mostly by material, so it's a
  sparring partner rather than a strong player.
* An AI opponent only chooses among up to ten turns the engine likes; a small model on a phone
  chooses close to randomly among them, and takes a while to answer.
* Online, there's no notification when your friend moves while the app is closed: their turn
  shows when you open it. The menu remembers one online game to continue, so joining another
  replaces it.
* Pieces are drawn with the Unicode chess symbols from the system font.

## License

The code is released under the [MIT License](LICENSE). Also in the app, with their licenses in
`app/src/main/assets/licenses/`:

* the Lora typeface (SIL Open Font License);
* Google's [LiteRT-LM](https://github.com/google-ai-edge/LiteRT-LM) runtime for on-device models
  (Apache License 2.0, with its third-party notices), and [OkHttp](https://square.github.io/okhttp/)
  (Apache License 2.0).

The on-device models are downloaded from Hugging Face only when you choose to, and come under their
own license (both on offer are Apache 2.0).

*5D Chess With Multiverse Time Travel* is named here only to say what inspired this project. Its
name belongs to its developers, who aren't affiliated with this project and haven't endorsed it.
