CREATE TABLE czytelnicy (
  id_czytelnika INT PRIMARY KEY,
  imie VARCHAR(50) NOT NULL,
  nazwisko VARCHAR(50) NOT NULL,
  email VARCHAR(100),
  data_rejestracji TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE autorzy (
  id_autora INT PRIMARY KEY,
  imie VARCHAR(50),
  nazwisko VARCHAR(50)
);

CREATE TABLE ksiazki (
  id_ksiazki INT PRIMARY KEY,
  tytul VARCHAR(200) NOT NULL,
  rok_wydania INT,
  id_autora INT,
  CONSTRAINT fk_autor FOREIGN KEY (id_autora) REFERENCES autorzy(id_autora)
);

CREATE TABLE wypozyczenia (
  id_wypozyczenia INT PRIMARY KEY,
  id_czytelnika INT,
  id_ksiazki INT,
  data_wypozyczenia TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  data_zwrotu TIMESTAMP,
  CONSTRAINT fk_czytelnik FOREIGN KEY (id_czytelnika) REFERENCES czytelnicy(id_czytelnika),
  CONSTRAINT fk_ksiazka FOREIGN KEY (id_ksiazki) REFERENCES ksiazki(id_ksiazki)
);
