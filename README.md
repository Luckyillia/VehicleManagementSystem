# 🚗 VehicleRentalSystem

System zarządzania wynajmem pojazdów napisany w języku Java. Projekt demonstruje podstawy programowania obiektowego, dziedziczenia, interfejsów oraz organizacji kodu w strukturze pakietów.

## 📦 Struktura projektu

```text
VehicleRentalSystem/
├── src/ 
│ └── com/ 
│ └── rental/ 
│ ├── Main.java 
│ ├── model/ 
│ │ ├── Vehicle.java 
│ │ ├── Car.java 
│ │ ├── Truck.java 
│ │ ├── Motorcycle.java 
│ ├── service/ 
│ │ └── RentalService.java 
│ └── util/
|   └── Rentable.java
```

## 🧠 Opis komponentów

- `model/` – klasy reprezentujące różne typy pojazdów (dziedziczące po klasie `Vehicle`).
- `util/` – interfejs `Rentable`, definiujący metodę `rent()` dla obiektów możliwych do wynajęcia.
- `service/` – logika wynajmu pojazdów, obliczanie kosztów.
- `Main.java` – punkt wejścia do aplikacji, symulujący wynajem pojazdów.

## 🚀 Uruchomienie

1. Sklonuj repozytorium:
  ```bash
  git clone https://github.com/twoje-repozytorium/VehicleRentalSystem.git
  ```

2. Przejdź do katalogu projektu:

  ```bash
  cd VehicleRentalSystem
  ```

3. Uruchom aplikację w środowisku Java (np. IntelliJ IDEA, Eclipse lub przez terminal):

  ```bash
  javac src/com/rental/Main.java
  java com.rental.Main
  ```

## 📚 Technologie
- Java 8+
- Programowanie obiektowe
- Struktura pakietów
- Interfejsy i dziedziczenie
