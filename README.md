# Biblioteksprojekt

En Java-konsolapplikation för att hantera ett mindre bibliotek. Användare kan skapa ett konto eller logga in, låna och lämna tillbaka böcker, visa sina lån och kontouppgifter samt lägga till eller ta bort tillgängliga exemplar av böcker.

## Så fungerar det

- När applikationen startar skapas en katalog med ett antal exempelböcker och användarkonton läses in från `database.json`.
- Användare loggar in med sitt kund-ID och lösenord, eller skapar ett konto och får då ett kund-ID.
- Efter inloggning ger en numrerad meny tillgång till att ta bort kontot, låna och lämna tillbaka böcker, visa lån eller användaruppgifter samt lägga till eller ta bort böcker.
- Kontouppgifter lagras som JSON i `database.json`.

## Krav

- Java Development Kit (JDK) 25 eller senare
- Apache Maven

Projektet använder Maven för att hämta beroenden och bygga applikationen.

## Bygg och kör

Kör följande kommandon från projektkatalogen (katalogen som innehåller `pom.xml` och `run.sh`):

```sh
chmod u+x run.sh
./run.sh
```

`chmod u+x run.sh` ger skriptet behörighet att köras av den aktuella användaren. Det behöver bara göras en gång per checkout. Om skriptet redan är körbart kan du hoppa över kommandot.

Skriptet bygger och installerar projektet med Maven, genererar Javadoc-dokumentationen och startar sedan konsolapplikationen. Du kan också köra skriptet utan att ändra dess behörigheter:

```sh
bash run.sh
```

Skriptet läser och skriver `database.json` i förhållande till den aktuella arbetskatalogen. Kör det därför från projektkatalogen.
