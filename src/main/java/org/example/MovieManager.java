package org.example;

public class MovieManager {
    private String[] movies = new String[0];
    private int limit;

    // Конструктор без параметров (лимит по умолчанию = 5)
    public MovieManager() {
        this.limit = 5;
    }

    // Конструктор с параметром для указания лимита
    public MovieManager(int limit) {
        this.limit = limit;
    }

    // Добавление нового фильма
    public void addMovie(String movie) {
        String[] newMovies = new String[movies.length + 1];
        System.arraycopy(movies, 0, newMovies, 0, movies.length);
        newMovies[newMovies.length - 1] = movie;
        movies = newMovies;
    }

    // Вывод всех фильмов в порядке добавления
    public String[] findAll() {
        return movies;
    }

    // Вывод последних добавленных фильмов (до limit штук) в обратном порядке
    public String[] findLast() {
        int resultLength;
        if (movies.length < limit) {
            resultLength = movies.length;
        } else {
            resultLength = limit;
        }

        String[] result = new String[resultLength];

        for (int i = 0; i < resultLength; i++) {
            result[i] = movies[movies.length - 1 - i];
        }

        return result;
    }
}
