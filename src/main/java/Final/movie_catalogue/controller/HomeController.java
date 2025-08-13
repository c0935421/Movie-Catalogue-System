package Final.movie_catalogue.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import Final.movie_catalogue.dto.MovieDto;
import Final.movie_catalogue.model.FavoriteMovie;
import Final.movie_catalogue.service.FavoriteService;
import Final.movie_catalogue.service.TmdbService;

@Controller
public class HomeController {

    private final TmdbService tmdbService;
    private final FavoriteService favoriteService;

    public HomeController(TmdbService tmdbService, FavoriteService favoriteService) {
        this.tmdbService = tmdbService;
        this.favoriteService = favoriteService;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "q", required = false) String query, Model model) {

        List<MovieDto> movies;

        if (query != null && !query.isEmpty()) {
            movies = tmdbService.search(query);
        } else {
            movies = tmdbService.trending();
        }

        model.addAttribute("movies", movies);

        // Add the list of favorite TMDb IDs to the model, so UI can disable favorite
        // buttons for them
        List<Long> favoriteIds = favoriteService.listFavorites().stream()
                .map(FavoriteMovie::getTmdbId)
                .toList();
        model.addAttribute("favoriteIds", favoriteIds);

        return "index";
    }

    // @PostMapping("/favorites/add")
    // public String addFavorite(@RequestParam Long id, RedirectAttributes
    // redirectAttrs) {
    // favoriteService.addFromTmdbId(id);
    // redirectAttrs.addFlashAttribute("message", "Added to favorites!");
    // return "redirect:/"; // Redirect back to home page after adding favorite
    // }
}
