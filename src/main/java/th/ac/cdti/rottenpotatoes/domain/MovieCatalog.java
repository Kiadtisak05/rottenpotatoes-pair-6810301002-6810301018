package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/** A read-only list of movies with the queries that the pages need. */
public final class MovieCatalog {

  private final List<Movie> movies;

  /** Keeps a copy of the given movies. */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
    checkRep();
  }

  /** Checks that no two movies have the same title, ignoring case. */
  private void checkRep() {
    Set<String> titles = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    for (Movie movie : movies) {
      if (!titles.add(movie.title())) {
        throw new IllegalArgumentException("duplicate title: " + movie.title());
      }
    }
  }

  /**
   * Returns the movies with this rating, sorted by title.
   *
   * @see #findByRating(Rating)
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted()
        .toList();
  }

  /** Returns every title, sorted without regard to case. */
  public List<String> titlesSorted() {
    return movies.stream()
        .sorted()
        .map(Movie::title)
        .toList();
  }

  /** Returns at most limit movies, the newest release first. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit)
        .toList();
  }

  /**
   * Returns the movies that have exactly the given rating.
   *
   * <p>Contract (committed before any implementation, A1):
   *
   * <ul>
   * <li>The result contains every movie whose {@link Movie#rating()} equals
   * {@code rating} and
   * no other movie.
   * <li>The result keeps the catalogue order, that is the order the movies were
   * given to the
   * constructor. It is not sorted.
   * <li>The result is unmodifiable: {@code add}, {@code remove} and {@code set}
   * on it throw
   * {@link UnsupportedOperationException}.
   * <li>When no movie has the rating, the result is an empty list, never
   * {@code null}.
   * <li>A {@code null} rating throws {@link NullPointerException} whose message
   * names the
   * parameter {@code rating}.
   * </ul>
   *
   * @param rating the rating to match
   * @return an unmodifiable list of the matching movies in catalogue order, empty
   *         when none
   * @throws NullPointerException if {@code rating} is {@code null}
   * @see #byRating(Rating)
   */
  public List<Movie> findByRating(Rating rating) {
    Objects.requireNonNull(rating, "rating");
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .toList();
  }

  /** Finds a movie by title without regard to case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}