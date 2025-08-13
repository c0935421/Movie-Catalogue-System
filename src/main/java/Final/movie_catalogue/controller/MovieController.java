package Final.movie_catalogue.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import Final.movie_catalogue.dto.MovieDto;
import Final.movie_catalogue.model.FavoriteMovie;
import Final.movie_catalogue.service.FavoriteService;
import Final.movie_catalogue.service.TmdbService;

@Controller
public class MovieController {

    private final TmdbService tmdbService;
    private final FavoriteService favoriteService;

    public MovieController(TmdbService tmdbService, FavoriteService favoriteService) {
        this.tmdbService = tmdbService;
        this.favoriteService = favoriteService;
    }

    @GetMapping("/movie/{id}")
    public String detail(@PathVariable Long id, Model model) {
        MovieDto movieDto = tmdbService.getDetails(id); // fetch movie details from TMDb
        boolean isFavorite = favoriteService.isFavorite(id); // check if this movie is favorite

        model.addAttribute("movie", movieDto);
        model.addAttribute("isFavorite", isFavorite);
        model.addAttribute("favorites", favoriteService.listFavorites());
        return "detail";
    }

    @PostMapping("/favorites/add/{id}")
    public String addFavorite(@PathVariable Long id) {
        favoriteService.addFromMovieDto(tmdbService.getDetails(id));
        return "redirect:/favorites";
    }

    @GetMapping("/favorites")
    public String listFavorites(Model model) {

        List<FavoriteMovie> favorites = favoriteService.listFavorites();
        model.addAttribute("favorites", favorites);

        return "favorites";
    }

    // @GetMapping("/movie/{id}")
    // public String getMovieDetails(@PathVariable Long id, Model model) {
    // MovieDto movieDto = tmdbService.getDetails(id); // fetch movie details from
    // TMDb
    // boolean isFavorite = favoriteService.isFavorite(id); // check if this movie
    // is favorite

    // model.addAttribute("movie", movieDto);
    // model.addAttribute("isFavorite", isFavorite);

    // return "movieDetails"; // your Thymeleaf template name
    // }

    @PostMapping("/favorites/remove/{id}")
    public String removeFavorite(@PathVariable Long id) {
        favoriteService.removeByTmdbId(id);
        return "redirect:/favorites";
    }
}
