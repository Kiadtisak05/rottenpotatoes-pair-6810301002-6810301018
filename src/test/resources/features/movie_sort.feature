Feature: Sort movies newest first
  As a moviegoer
  So that I can find recent movies without scrolling
  I want the movie list to show the newest release first
 
  Scenario: Happy path - the newest release comes first
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    And a movie "Men In Black" rated "PG-13" released in 1997 is in the catalog
    And a movie "Aladdin" rated "G" released in 1992 is in the catalog
    When I sort movies newest first
    Then I should see the titles "Men In Black, Aladdin, Alien" in that order
 
  Scenario: Sad path - the catalog is empty
    Given the catalog is empty
    When I sort movies newest first
    Then I should see no movies
