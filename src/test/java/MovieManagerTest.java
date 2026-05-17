import org.example.MovieManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MovieManagerTest {
    @Test
    void shouldAddMovie() {
        MovieManager manager = new MovieManager();
        manager.addMovie("Бладшот");
        String[] expected = {"Бладшот"};
        assertArrayEquals(expected, manager.findAll());
    }

    @Test
    void shouldAddMultipleMovies() {
        MovieManager manager = new MovieManager();
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");
        String[] expected = {"Бладшот", "Вперёд", "Отель Белград"};
        assertArrayEquals(expected, manager.findAll());
    }

    @Test
    void shouldFindAllWhenEmpty() {
        MovieManager manager = new MovieManager();
        String[] expected = {};
        assertArrayEquals(expected, manager.findAll());
    }

    @Test
    void shouldFindLastWithDefaultLimitLessThanMovies() {
        MovieManager manager = new MovieManager();
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");
        manager.addMovie("Джентльмены");
        manager.addMovie("Человек-невидимка");
        manager.addMovie("Тролли");
        manager.addMovie("Номер один");

        String[] expected = {"Номер один", "Тролли", "Человек-невидимка", "Джентльмены", "Отель Белград"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWithDefaultLimitMoreThanMovies() {
        MovieManager manager = new MovieManager();
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");

        String[] expected = {"Отель Белград", "Вперёд", "Бладшот"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWithCustomLimit() {
        MovieManager manager = new MovieManager(3);
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");
        manager.addMovie("Джентльмены");
        manager.addMovie("Человек-невидимка");

        String[] expected = {"Человек-невидимка", "Джентльмены", "Отель Белград"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWithCustomLimitMoreThanMovies() {
        MovieManager manager = new MovieManager(10);
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");

        String[] expected = {"Вперёд", "Бладшот"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWhenEmpty() {
        MovieManager manager = new MovieManager();
        String[] expected = {};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWithLimitZero() {
        MovieManager manager = new MovieManager(0);
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");

        String[] expected = {};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void shouldFindLastWhenExactlyLimit() {
        MovieManager manager = new MovieManager(3);
        manager.addMovie("Бладшот");
        manager.addMovie("Вперёд");
        manager.addMovie("Отель Белград");

        String[] expected = {"Отель Белград", "Вперёд", "Бладшот"};
        assertArrayEquals(expected, manager.findLast());
    }
}
