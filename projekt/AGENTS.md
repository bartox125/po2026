# Symulator Systemu Plików — instrukcje dla agenta

Projekt zaliczeniowy z Programowania Obiektowego 2026/27 (temat 16 z ../Projekty.txt), robią go dwie osoby.
Aplikacja symuluje system plików w pamięci: drzewo katalogów i plików, prawa dostępu w stylu uniksowym, konta
z logowaniem i zapis struktury do pliku. Terminy: deklaracja 15.12.2026, oddanie (push) 27.01.2027.

Dokumentacja, komentarze i komunikaty dla użytkownika są po polsku. Identyfikatory w kodzie i diagramach są
bez polskich znaków (Uzytkownik, WezelSystemuPlikow).

## Wymagania z treści zadania

- Drzewo katalogów i plików w pamięci; operacje: utwórz, usuń, przenieś, prawa dostępu.
- Serializacja całej struktury do pliku.
- Logowanie. *Tylko administrator* tworzy użytkowników i zmienia ich hasła.

## Stack

Java 21 (maven.compiler.release; lokalnie może być nowszy JDK), Maven, JavaFX 21 z FXML (MVC), Gson (JSON),
jBCrypt (hasła), JUnit Jupiter (testy), PlantUML (diagramy). Wersje są w pom.xml.

## Układ katalogów

projekt/
src/main/java/systemplikow/{model,wyjatki,persystencja,gui}/   kod; klasa X = plik X.java
src/main/resources/systemplikow/gui/                           widoki .fxml
src/test/java/systemplikow/<pakiet>/                           testy JUnit
uml/    diagramy .puml i render.sh      docs/   PLAN.md, DECYZJE.md

Kod jeszcze nie powstał (src/ jest pusty), są diagramy i plan. Pakiety Javy odpowiadają pakietom z diagramu klas.

## Komendy

.\mvnw.cmd test            # testy (PowerShell / cmd; w repo jest tylko mvnw.cmd, brak skryptu mvnw)
.\mvnw.cmd javafx:run      # uruchomienie GUI (klasa startowa do ustawienia w pom.xml, gdy powstanie Aplikacja)
bash uml/render.sh         # sprawdza składnię .puml; "png" renderuje do uml/render/. Wymaga `plantuml` w PATH lub PLANTUML_JAR

## Mapa dokumentacji

| Plik | Do czego |
|---|---|
| uml/03-diagram-klas.puml | *Źródło prawdy dla kodu:* klasy, pola, sygnatury, relacje, notatki projektowe |
| uml/02-sekwencja-*.puml | Dokładny przebieg operacji (12 plików): kolejność wywołań, kontrola uprawnień, gałęzie błędów |
| uml/01-przypadki-uzycia.puml | Co system ma robić, aktorzy, include`/extend` |
| uml/04-diagram-obiektow.puml | Przykładowy stan w pamięci (pomocniczy) |
| docs/DECYZJE.md | Ustalone decyzje D1–D33 i pytania otwarte |
| docs/PLAN.md | Podział zadań między programistów A i B, zależności, zasady współpracy |

## Jak zacząć pracę

1. Zapytaj użytkownika, czy jest programistą *A* (drzewo i uprawnienia) czy *B* (konta, sesja, zapis).
2. Z docs/PLAN.md bierz tylko zadania z jego kolumny, których zależności są już odhaczone [x].
3. Przed implementacją metody otwórz jej sekwencję w uml/02-* i sygnaturę w uml/03-diagram-klas.puml.
4. Po skończeniu odhacz zadanie w docs/PLAN.md w tym samym commicie. Gałąź na zadanie, np. a/A3-kontrola-dostepu.

## Reguły

1. *Diagram klas jest źródłem prawdy.* Nazwy klas, pól i metod w kodzie są identyczne jak w 03-diagram-klas.puml
   (- pole prywatne, + publiczne). Zmiana sygnatury lub relacji: najpierw diagram (osobny commit), potem kod,
   i uruchom uml/render.sh. Zmiana wymaga zgody drugiej osoby.
2. *Model nie zna GUI.* Pakiet model nie importuje JavaFX. Kontrolery znają model, nie odwrotnie.
3. **Uprawnienia sprawdza wyłącznie KontrolaDostepu.** Operacje w SystemPlikow wołają jej metody wymagaj*.
   Nie dubluj reguł gdzie indziej.
4. *Hasła tylko jako hash BCrypt.* Jawne hasło nie trafia do pola, pliku ani logu.
5. **Gson i Files tylko w pakiecie persystencja.** Właściciel węzła jest zapisywany jako login (String), nie jako obiekt.
6. **Wyjątki domenowe dziedziczą po SystemPlikowException, który jest sprawdzany (extends Exception, D31).**
   Warstwa GUI je łapie i pokazuje jako komunikat.
7. **SystemPlikow to fasada, nie „klasa-Bóg”.** Reguły uprawnień, I/O i haszowanie zostają w swoich klasach.
   Plik jest wspólny dla A i B: zmieniaj tylko ciała swoich metod, nie przestawiaj kolejności i nie formatuj całego pliku.
8. *Nie zmieniaj ustalonych decyzji* z docs/DECYZJE.md bez zgody użytkownika. Pytania otwarte zgłoś zamiast zgadywać.
   Nowa decyzja dostaje kolejny numer D….
9. *Testy:* JUnit w src/test/java/systemplikow/<pakiet>/. Priorytet: KontrolaDostepu i serializacja.
   Przed merge do main ma przechodzić .\mvnw.cmd test, także testy drugiej osoby.

## Czego nie robić

- Nie edytuj wyrenderowanych PNG, źródłem są .puml. Katalogi uml/render/ i dane/ są w .gitignore.
- Nie dodawaj klas „na zapas”: każda wynika z uczestnika sekwencji lub przypadku użycia.
- Nie ruszaj ../lab/ ani ../Projekty.txt.