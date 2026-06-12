Feature: System Zarządzania Zadaniami
  Jako użytkownik chcę zarządzać listą zadań
  Aby śledzić postęp swojej pracy

  Scenario: Dodawanie nowego zadania
    Given lista zadań jest pusta
    When dodaję zadanie "Zrób zakupy"
    Then lista zadań powinna zawierać "Zrób zakupy"
    And zadanie "Zrób zakupy" powinno być incomplete

  Scenario: Dodawanie wielu zadań
    Given lista zadań jest pusta
    When dodaję zadanie "Zadanie A"
    And dodaję zadanie "Zadanie B"
    Then lista zadań powinna zawierać "Zadanie A"
    And lista zadań powinna zawierać "Zadanie B"

  Scenario: Oznaczanie zadania jako ukończone
    Given lista zadań jest pusta
    And dodałem zadanie "Napisz raport"
    When oznaczam "Napisz raport" jako complete
    Then zadanie "Napisz raport" powinno być complete

  Scenario: Usuwanie zadania z listy
    Given lista zadań jest pusta
    And dodałem zadanie "Posprzątaj dom"
    When usuwam "Posprzątaj dom" z listy
    Then lista zadań nie powinna zawierać "Posprzątaj dom"

  Scenario: Wyświetlanie zadań z podziałem na complete i incomplete
    Given lista zadań jest pusta
    And dodałem zadanie "Zadanie 1"
    And dodałem zadanie "Zadanie 2"
    And dodałem zadanie "Zadanie 3"
    When oznaczam "Zadanie 1" jako complete
    Then lista zadań complete powinna zawierać "Zadanie 1"
    And lista zadań incomplete powinna zawierać "Zadanie 2"
    And lista zadań incomplete powinna zawierać "Zadanie 3"

  Scenario: Nowo dodane zadanie ma status incomplete
    Given lista zadań jest pusta
    When dodaję zadanie "Nowe zadanie"
    Then zadanie "Nowe zadanie" powinno być incomplete
