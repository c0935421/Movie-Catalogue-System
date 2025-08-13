package Final.movie_catalogue.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Final.movie_catalogue.model.FavoriteMovie;

import java.util.Optional;

public interface FavoriteMovieRepository extends JpaRepository<FavoriteMovie, Long> {
    Optional<FavoriteMovie> findByTmdbId(Long tmdbId);

    void deleteByTmdbId(Long tmdbId);
}
