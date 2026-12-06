package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * The release rules of Rotten Potatoes that depend on the release date.
 *
 * <p>
 * A rating is required for every movie released on or after 1 November 1968,
 * the day the MPAA
 * rating system started. Movies released before that day may be shown without a
 * rating. The other
 * release rule, release year 1930 or later, belongs to {@link Movie} and is not
 * repeated here.
 *
 * <p>
 * This class has no state; all methods are pure functions of their arguments.
 */
public final class ReleasePolicy {

  /** First day on which a rating is required. */
  public static final LocalDate MPAA_START = LocalDate.of(1968, 11, 1);

  private ReleasePolicy() {
  }

  /**
   * Tells whether a movie released on this date must carry a rating.
   *
   * @param releaseDate the release date of the movie
   *                    TODO 1.1: @return, true if and only if {@code releaseDate}
   *                    is on or after 1 November 1968, or later. Earlier dates
   *                    return false.
   *                    TODO 1.2: @throws, NullPointerException if
   *                    {@code releaseDate} is null
   */
  public static boolean requiresRating(LocalDate releaseDate) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return !releaseDate.isBefore(MPAA_START);
  }

  /**
   * Tells whether a movie with this release date and rating satisfies the policy.
   *
   * @param releaseDate the release date of the movie
   *                    TODO 1.3: @param rating, may it be null because
   *                    the movie has no rating.
   *                    TODO 1.4: @return, true if and only if the
   *                    movie has a rating or
   *                    its release date does not require one.
   *                    TODO 1.5: @throws, NullPointerException if
   *                    {@code releaseDate} is null, even when a rating
   *                    is provided
   */
  public static boolean isAllowed(LocalDate releaseDate, Rating rating) {
    Objects.requireNonNull(releaseDate, "releaseDate");
    return rating != null || !requiresRating(releaseDate);
  }
}