package Final.movie_catalogue.controller;

import Final.movie_catalogue.dto.MovieDto;
import Final.movie_catalogue.service.FavoriteService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @PostMapping("/favorites/add")
    public String addFavorite(@RequestParam Long id) {
        // Call your service method to add a favorite by TMDb id
        favoriteService.addFromTmdbId(id);

        // Redirect back to home or wherever you want after adding favorite
        return "redirect:/";
    }

    @PostMapping("/favorites/toggle")
    public String toggleFavorite(@RequestParam Long id, RedirectAttributes redirectAttrs) {
        if (favoriteService.isFavorite(id)) {
            favoriteService.removeByTmdbId(id);
            redirectAttrs.addFlashAttribute("message", "Removed from favorites.");
        } else {
            favoriteService.addFromTmdbId(id);
            redirectAttrs.addFlashAttribute("message", "Added to favorites.");
        }
        return "redirect:/"; // Redirect back to home or favorites page
    }

}
