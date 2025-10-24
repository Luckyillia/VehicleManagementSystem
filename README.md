# 🚗 VehicleRentalSystem

Zaawansowany system zarządzania wynajmem pojazdów napisany w języku Java. Projekt demonstruje profesjonalne podejście do programowania obiektowego z zastosowaniem wzorców projektowych, separacji odpowiedzialności (SRP) i czystej architektury.

## ✨ Główne cechy

- ✅ Wynajmowanie pojazdów z różnych kategorii
- ✅ Zarządzanie flotą pojazdów
- ✅ Historia wynajmów z możliwością anulowania
- ✅ Aktywne wynajmy w czasie rzeczywistym
- ✅ Statystyki wynajmów (przychód, liczba transakcji)
- ✅ Interaktywne menu konsolowe
- ✅ Obsługa błędów i walidacja danych

## 📦 Struktura projektu

```text
VehicleRentalSystem/
├── src/com/rental/
│   ├── Main.java                    # Punkt wejścia aplikacji
│   ├── model/
│   │   ├── Vehicel.java            # Klasa abstrakcyjna pojazdu
│   │   ├── Car.java                # Samochód osobowy (100 PLN/dzień)
│   │   ├── Truck.java              # Ciężarówka (150 PLN/dzień)
│   │   ├── Motorcycle.java         # Motocykl (70 PLN/dzień)
│   │   ├── Boat.java               # Łódź/Jet Ski (120 PLN/dzień)
│   │   ├── Rental.java             # Model wynajęcia
│   │   └── VehicleCategory.java    # Enum kategorii pojazdów
│   ├── service/
│   │   ├── RentalService.java      # Obsługa wynajmów
│   │   └── RentalHistory.java      # Zarządzanie historią wynajmów
│   ├── controller/
│   │   └── RentalController.java   # Logika biznesowa
│   ├── ui/
│   │   ├── MenuManager.java        # Zarządzanie menu i wejściem
│   │   └── DisplayManager.java     # Wyświetlanie komunikatów
│   └── util/
│       └── Rentable.java           # Interfejs wynajmu
└── README.md
```

## 🧠 Architektura

Projekt wykorzystuje czystą architekturę z podziałem na warstwy:

- **Model** (`model/`) – Reprezentacja danych (pojazdy, wynajęcia)
- **Service** (`service/`) – Logika biznesowa (historia, statystyki)
- **Controller** (`controller/`) – Orchestracja operacji
- **UI** (`ui/`) – Interfejs użytkownika (menu, komunikaty)
- **Util** (`util/`) – Interfejsy i narzędzia

## 📋 Funkcjonalności

### 1. Wynajmowanie pojazdów
- Wynajęcie pojedynczego pojazdu
- Wynajęcie losowego pojazdu
- Wynajęcie wielu pojazdów jednocześnie
- Automatyczne obliczanie kosztów

### 2. Zarządzanie flotą
- Wyświetlanie dostępnych pojazdów pogrupowanych po kategoriach
- Usuwanie pojazdu z floty po wynajęciu
- Zwracanie pojazdu do floty po anulowaniu wynajęcia

### 3. Historia i statystyki
- Pełna historia wszystkich wynajmów
- Wyświetlanie aktywnych wynajmów
- Statystyki: liczba wynajmów, przychód
- Oznaczenie statusu wynajęcia (aktywne/anulowane)

### 4. Anulowanie wynajmów
- Wybór wynajęcia do anulowania
- Zmiana statusu na "anulowane"
- Zwrot pojazdu do dostępnych

## 🚀 Uruchomienie

### Wymagania
- Java 8 lub nowsza
- Kompilator javac

### Instrukcja

1. Przejdź do katalogu projektu:
```bash
cd c:\Users\izaichenko\IdeaProjects\untitled
```

2. Skompiluj projekt:
```bash
javac -d out src/com/rental/*.java src/com/rental/model/*.java src/com/rental/service/*.java src/com/rental/controller/*.java src/com/rental/ui/*.java src/com/rental/util/*.java
```

3. Uruchom aplikację:
```bash
java -cp out com.rental.Main
```

Lub w IntelliJ IDEA: kliknij Run → Run 'Main'

## 📖 Instrukcja użytkownika

Po uruchomieniu aplikacji pojawi się menu z 10 opcjami:

```
1. Wynajmij pojazd           - Wybierz pojazd i liczbę dni
2. Wyświetl cennik           - Pokaż ceny wynajmu
3. Wynajmij losowy pojazd    - Automatyczne wynajęcie na 3 dni
4. Wynajmij wiele pojazdów   - Wynajęcie kilku pojazdów naraz
5. Wyświetl dostępne pojazdy - Lista dostępnych pojazdów
6. Wyświetl aktywne wynajmy  - Bieżące wynajęcia
7. Historia wynajmów         - Wszystkie wynajęcia (aktywne + anulowane)
8. Statystyki wynajmów       - Liczba wynajmów, przychód
9. Anuluj wynajęcie          - Anulowanie wynajęcia i zwrot pojazdu
10. Wyjdź                    - Zamknięcie aplikacji
```

## 💰 Cennik wynajmu (za dzień)

| Typ pojazdu | Cena |
|-------------|------|
| 🚗 Samochód osobowy | 100 PLN |
| 🚚 Ciężarówka | 150 PLN |
| 🏍️ Motocykl | 70 PLN |
| ⛵ Łódź/Jet Ski | 120 PLN |

## 🎯 Wzorce projektowe

- **MVC** - Separacja modelu, widoku i kontrolera
- **Singleton** - RentalHistory (jedna instancja na aplikację)
- **Strategy** - Różne strategie wynajmu (pojedynczy, losowy, wielokrotny)
- **Factory** - Tworzenie pojazdów

## 📚 Technologie i koncepcje

- Java 8+
- Programowanie obiektowe (OOP)
- Dziedziczenie i polimorfizm
- Interfejsy
- Kolekcje (ArrayList, List)
- Strumienie (Stream API)
- Enumeracje
- Obsługa wyjątków
- Struktura pakietów

## 🔧 Rozszerzenia

Możliwe rozszerzenia projektu:

- [ ] Baza danych (SQL)
- [ ] Interfejs graficzny (JavaFX/Swing)
- [ ] Eksport raportu do PDF
- [ ] System rezerwacji
- [ ] Obliczanie kar za opóźnienie
- [ ] Integracja z systemem płatności
- [ ] Testy jednostkowe (JUnit)

## 👨‍💻 Autor

Projekt edukacyjny demonstrujący dobre praktyki programowania w Javie.

## 📄 Licencja

MIT License - wolne do użytku edukacyjnego i komercyjnego.
