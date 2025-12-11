## 👩‍💻 Aluna:

**Maria Clara Ribeiro de Menezes**

---

# ⚙️ Projeto Command – Sistema de Controle de Luz em Smart Home

Este projeto apresenta uma **implementação do padrão de projeto Command em Java**, aplicada a um cenário de **automação residencial**, no qual uma luz inteligente pode ser ligada ou desligada através de comandos encapsulados.

O sistema permite **executar e desfazer ações** (undo) utilizando objetos comando, ilustrando como o padrão Command favorece o desacoplamento entre quem solicita a ação e quem realmente a executa.

---

## 📖 Sobre o Padrão Utilizado

O **Command** é um **padrão comportamental** que transforma solicitações em objetos independentes.  
Isso permite armazenar, enfileirar, registrar e desfazer operações sem que o invocador conheça os detalhes de implementação do receptor.

Neste projeto:

- A classe `Luz` representa o **Receiver**, responsável por:
    - ligar a luz;
    - desligar a luz;
    - manter seu estado atual.

- A interface `Tarefa` define o **Command**, contendo:
    - `executar()` — realiza a ação;
    - `cancelar()` — desfaz a ação.

- As classes `LigarLuzTarefa` e `DesligarLuzTarefa` são **Concrete Commands**, implementando ações específicas sobre a luz.

- A classe `ControladorSmartHome` atua como o **Invoker**, responsável por:
    - executar comandos;
    - armazenar o histórico de comandos;
    - desfazer a última ação com `cancelarUltimaTarefa()`.

Este padrão é ideal para sistemas:
- com histórico


## 📌 Diagrama de Classes

![Diagrama UML](DiagramaDeClasses.png)

---
