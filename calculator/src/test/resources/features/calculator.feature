Feature: Kalkulator
  Jako użytkownik chcę wykonywać podstawowe operacje arytmetyczne

  Scenario Outline: Dodawanie
    Given mam kalkulator
    When dodaję <a> i <b>
    Then wynik powinien wynosić <wynik>

    Examples:
      | a   | b   | wynik |
      | 2   | 3   | 5     |
      | -1  | 1   | 0     |
      | 0   | 0   | 0     |
      | 10  | -4  | 6     |

  Scenario Outline: Odejmowanie
    Given mam kalkulator
    When odejmuję <b> od <a>
    Then wynik powinien wynosić <wynik>

    Examples:
      | a  | b | wynik |
      | 5  | 3 | 2     |
      | 0  | 5 | -5    |
      | 10 | 3 | 7     |

  Scenario Outline: Mnożenie
    Given mam kalkulator
    When mnożę <a> przez <b>
    Then wynik powinien wynosić <wynik>

    Examples:
      | a  | b   | wynik |
      | 3  | 4   | 12    |
      | -2 | 5   | -10   |
      | 0  | 100 | 0     |

  Scenario Outline: Dzielenie
    Given mam kalkulator
    When dzielę <a> przez <b>
    Then wynik powinien wynosić <wynik>

    Examples:
      | a  | b | wynik |
      | 10 | 2 | 5     |
      | 9  | 3 | 3     |
      | -6 | 2 | -3    |

  Scenario: Dzielenie przez zero
    Given mam kalkulator
    When dzielę 10 przez 0
    Then powinien zostać rzucony wyjątek ArithmeticException
