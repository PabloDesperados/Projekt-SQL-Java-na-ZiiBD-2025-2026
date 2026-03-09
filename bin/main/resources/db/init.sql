-- DDL provided by user (copied)
CREATE TABLE czytelnicy (
    id_czytelnika INT PRIMARY KEY,
    imie VARCHAR2(50) NOT NULL,
    nazwisko VARCHAR2(50) NOT NULL,
    email VARCHAR2(100) UNIQUE,
    data_rejestracji DATE DEFAULT SYSDATE
);

CREATE TABLE autorzy (
    id_autora INT PRIMARY KEY,
    imie VARCHAR2(50),
    nazwisko VARCHAR2(50)
);

CREATE TABLE ksiazki (
    id_ksiazki INT PRIMARY KEY,
    tytul VARCHAR2(200) NOT NULL,
    rok_wydania NUMBER,
    id_autora NUMBER,
    CONSTRAINT fk_autor FOREIGN KEY (id_autora) REFERENCES autorzy(id_autora)
);

CREATE TABLE wypozyczenia (
    id_wypozyczenia INT PRIMARY KEY,
    id_czytelnika NUMBER,
    id_ksiazki NUMBER,
    data_wypozyczenia DATE DEFAULT SYSDATE,
    data_zwrotu DATE,
    CONSTRAINT fk_czytelnik FOREIGN KEY (id_czytelnika) REFERENCES czytelnicy(id_czytelnika),
    CONSTRAINT fk_ksiazka FOREIGN KEY (id_ksiazki) REFERENCES ksiazki(id_ksiazki)
);
