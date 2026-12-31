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
    <li><a href="#architecture">Architecture</a></li>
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

<div align="center">
  <a href="preview/demo.mp4"><img src="preview/demo.gif" alt="Aviator gameplay" width="800"></a>
  <br>
  <a href="preview/demo.mp4">Click here to watch/download the video demo »</a>
</div>

This repository contains **Aviator**, an academic project developed from scratch in **2024** for the *Modelling and Programming (Modelação e Programação)* course at **[ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)**.

The primary goal of this project is to practise object-oriented programming, graphical interfaces, events and XML persistence. All money is virtual: there are no payments of any kind.

> [!NOTE]
> The interface is in Portuguese. The project was revised after the course to fix the balance rules, protect the passwords and add tests.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Built With

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Game Round:** the multiplier rises until the plane flies away. Withdraw in time to win, or lose the bet.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/game.png" alt="Round in progress" width="390"><br><em>Round in progress</em></td>
      <td align="center"><img src="preview/crashed.png" alt="The plane flew away" width="390"><br><em>The plane flew away</em></td>
    </tr>
  </table>
</div>

**Accounts:** registration, login, deposits and withdrawals of virtual money.

<div align="center">
  <table>
    <tr>
      <td align="center"><img src="preview/login.png" alt="Login" width="340"><br><em>Login</em></td>
      <td align="center"><img src="preview/register.png" alt="Registration" width="340"><br><em>Registration</em></td>
    </tr>
  </table>
</div>

**Protected Passwords:** only a salted PBKDF2 hash is written to the XML file.

**Validated Operations:** negative amounts, overdrafts and duplicate phone numbers are rejected.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ARCHITECTURE -->
## Architecture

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

<!-- LESSONS LEARNED -->
## Lessons Learned

* **One source of truth:** the bet leaves the balance once, when the round starts.
* **Separate rules and windows:** the game logic can be tested without opening the interface.
* **Swing threads:** the interface is updated with a Swing `Timer`, on the correct thread.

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

Belarmino Sacate - [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/) - [GitHub Profile](https://github.com/belarminooO)

Project Link: [https://github.com/belarminooO/aviator-crash-game](https://github.com/belarminooO/aviator-crash-game)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)
* [Java Swing documentation](https://docs.oracle.com/javase/tutorial/uiswing/)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
