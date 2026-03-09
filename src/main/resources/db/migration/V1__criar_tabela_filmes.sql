CREATE TABLE filmes(
    id SERIAL PRIMARY KEY,
    titulo TEXT NOT NULL,
    diretor TEXT NOT NULL,
    genero TEXT NOT NULL,
    ano_lancamento INTEGER NOT NULL,
    image TEXT
);
