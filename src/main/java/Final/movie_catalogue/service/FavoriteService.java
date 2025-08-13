package Final.movie_catalogue.service;

import java.util.List;
import java.util.Optional;

import Final.movie_catalogue.repository.FavoriteMovieRepository;
import Final.movie_catalogue.model.FavoriteMovie;
import Final.movie_catalogue.dto.MovieDto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FavoriteService {

    private final FavoriteMovieRepository repo;
    private final TmdbService tmdbService;

    public FavoriteService(FavoriteMovieRepository repo, TmdbService tmdbService) {
        this.repo = repo;
        this.tmdbService = tmdbService;
    }

    public List<FavoriteMovie> listFavorites() {
        return repo.findAll();
    }

    public void addFromMovieDto(MovieDto dto) {
        Optional<FavoriteMovie> existing = repo.findByTmdbId(dto.id);
        if (existing.isEmpty()) {
            FavoriteMovie fav = new FavoriteMovie();
            fav.setTmdbId(dto.id);
            fav.setTitle(dto.title);
            fav.setPosterPath(dto.posterPath);
            fav.setReleaseDate(dto.releaseDate);
            fav.setRating(dto.voteAverage);
            fav.setOverview(dto.overview);
            repo.save(fav);
        }
    }

    public void addFromTmdbId(Long tmdbId) {
        if (repo.findByTmdbId(tmdbId).isPresent()) {
            return; // Already a favorite, do nothing
        }
        MovieDto movie = tmdbService.getDetails(tmdbId);
        if (movie != null) {
            addFromMovieDto(movie);
        }
    }

    @Transactional
    public void removeByTmdbId(Long tmdbId) {
        repo.deleteByTmdbId(tmdbId);
    }

    public boolean isFavorite(Long tmdbId) {
        return repo.findByTmdbId(tmdbId).isPresent();
    }

}
