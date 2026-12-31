<a id="readme-top"></a>

<!-- PROJECT HEADER -->
<div align="center">
  <h3 align="center">Aviator</h3>

  <p align="center">
    A desktop crash game in Java Swing, played with a virtual balance
    <br />
    <a href="#about-the-project"><strong>Explore the Documentation »</strong></a>
    <br />
    <br />
    <a href="https://github.com/belarminooO/aviator-crash-game/issues">Report Bug</a>
    ·
    <a href="https://github.com/belarminooO/aviator-crash-game/issues">Request Feature</a>
  </p>
</div>

<!-- TABLE OF CONTENTS -->
<details>
  <summary>Table of Contents</summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
        <li><a href="#features--key-highlights">Features & Key Highlights</a></li>
      </ul>
    </li>
    <li><a href="#class-diagram">Class Diagram</a></li>
    <li>
      <a href="#how-it-works">How It Works</a>
      <ul>
        <li><a href="#life-of-a-round">Life of a Round</a></li>
      </ul>
    </li>
    <li><a href="#lessons-learned">Lessons Learned</a></li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation--running-locally">Installation & Running Locally</a></li>
      </ul>
    </li>
    <li><a href="#usage">Usage</a></li>
    <li><a href="#contact">Contact</a></li>
    <li><a href="#acknowledgments">Acknowledgments</a></li>
  </ol>
</details>

---

<!-- ABOUT THE PROJECT -->
## About The Project

**Aviator** is a desktop game inspired by the popular "crash" games. A plane takes off and a multiplier rises with it. The player decides when to leave: withdrawing in time multiplies the bet, but waiting too long loses everything, because the plane can fly away at any moment.

The project was developed from scratch in **2024** for the *Modelling and Programming (Modelação e Programação)* course at **[ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)**. It is a complete application and not only a game window: players register, log in, deposit a virtual amount and find the same balance when they come back.

Behind the interface, the project practises the main subjects of the course: inheritance and interfaces, events, timers, sound, custom drawing and XML files. The rules of a round are separated from the windows, so they can be tested without opening the game.

<div align="center">
  <a href="preview/demo.mp4"><img src="preview/demo.webp" alt="Aviator: registration, login and three rounds" width="800"></a>
  <br>
  <a href="preview/demo.mp4">Click here to watch/download the video demo »</a>
</div>

### Built With

* ![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
* ![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Game Round:** the multiplier starts at 1.0x and rises 0.1 every half second, until a random limit that the player cannot see.

<div align="center">
  <img src="preview/game.png" alt="Round in progress: the bet has already left the balance" width="800">
  <br>
  <em>Round in progress: the bet has already left the balance</em>
</div>

**Win or Lose:** pressing **Retirada** in time pays the bet times the multiplier. If the plane flies away first, the bet is lost.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/win.png" alt="Withdrawal in time" width="390"><br><em>Withdrawal in time</em></td>
      <td align="center"><img src="preview/crashed.png" alt="The plane flew away" width="390"><br><em>The plane flew away</em></td>
    </tr>
  </table>
</div>

**Round History:** the last eight multipliers stay at the top of the window, green from 2x and red below it.

**Accounts:** registration and login with name, phone number and password, and virtual deposits and withdrawals.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/login.png" alt="Login" width="390"><br><em>Login</em></td>
      <td align="center"><img src="preview/register.png" alt="Registration" width="390"><br><em>Registration</em></td>
    </tr>
  </table>
</div>

**Protected Passwords:** only a salted PBKDF2 hash, with 120,000 iterations, is written to the XML file.

**Validated Operations:** negative amounts, bets above the balance and duplicate phone numbers are rejected with a clear message.

**Sound and Style:** sound effects follow the round, and all windows share the same colours, buttons and fonts.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- CLASS DIAGRAM -->
## Class Diagram

```mermaid
classDiagram
    Pessoa <|-- Usuario
    AccountOperations <|.. Usuario
    LoginMenu --> UsuarioXML
    SignMenu --> UsuarioXML
    GamePanel --> UsuarioXML
    GamePanel --> Ronda
    Ronda --> Usuario
    class Ronda {
        +subir() boolean
        +retirar() double
    }
    class UsuarioXML {
        +registar()
        +login()
        +guardarSaldo()
    }
```

The rules of a round are in `Ronda` and the storage is in `UsuarioXML`. The windows only show the state and send the actions.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- HOW IT WORKS -->
## How It Works

### Life of a Round

```mermaid
flowchart LR
    A[Bet leaves the balance] --> B[Multiplier rises 0.1]
    B --> C{Limit reached?}
    C -- yes --> L[Bet is lost]
    C -- no --> D{Player withdraws?}
    D -- no --> B
    D -- yes --> W[Bet x multiplier is paid]
    W --> S[(XML file)]
```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- LESSONS LEARNED -->
## Lessons Learned

* **One source of truth:** the bet leaves the balance once, when the round starts.
* **Separate rules and windows:** the game logic can be tested without opening the interface.
* **Swing threads:** the interface is updated with a Swing `Timer`, on the correct thread.
* **Object-oriented design:** a user is a person who can also move money, so the class extends `Pessoa` and implements `AccountOperations`.
* **Fair randomness:** the limit is chosen when the round starts. The button can never change the result.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- GETTING STARTED -->
## Getting Started

### Prerequisites

* JDK 11 or later

### Installation & Running Locally

1. Clone the repository
   ```bash
   git clone https://github.com/belarminooO/aviator-crash-game.git
   cd aviator-crash-game
   ```
2. Start the game
   ```bash
   cd AVIATOR_PROJECT
   ./run.sh
   ```
3. Run the tests
   ```bash
   ./run.sh test
   ```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- USAGE -->
## Usage

1. Create an account with a name, a nine-digit phone number and a password.
2. Deposit a virtual amount.
3. Enter a bet and press **Aposta**.
4. Press **Retirada** before the plane flies away.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- CONTACT -->
## Contact

Belarmino Sacate

<img src="https://skillicons.dev/icons?i=linkedin" width="20" alt="LinkedIn"/> [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/)

<img src="https://skillicons.dev/icons?i=gmail" width="20" alt="Email"/> [belarmino.s.bs@gmail.com](mailto:belarmino.s.bs@gmail.com)

Project Link: [https://github.com/belarminooO/aviator-crash-game](https://github.com/belarminooO/aviator-crash-game)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)
* [Java Swing documentation](https://docs.oracle.com/javase/tutorial/uiswing/)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
