package Final.movie_catalogue.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import Final.movie_catalogue.dto.MovieDto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class TmdbService {

    private final WebClient webClient;
    private final String apiKey;
    private final ObjectMapper mapper = new ObjectMapper();

    public TmdbService(WebClient tmdbWebClient, @Value("${tmdb.api.key}") String apiKey) {
        this.webClient = tmdbWebClient;
        this.apiKey = apiKey;
    }

    public List<MovieDto> trending() {
        JsonNode root = webClient.get()
                .uri(uri -> uri.path("/trending/movie/week")
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        List<MovieDto> out = new ArrayList<>();
        root.get("results").forEach(node -> {
            try {
                out.add(mapper.treeToValue(node, MovieDto.class));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        return out;
    }

    public List<MovieDto> search(String query) {
        JsonNode root = webClient.get()
                .uri(uri -> uri.path("/search/movie")
                        .queryParam("api_key", apiKey)
                        .queryParam("query", query)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        List<MovieDto> out = new ArrayList<>();
        root.get("results").forEach(node -> {
            try {
                out.add(mapper.treeToValue(node, MovieDto.class));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        return out;
    }

    public MovieDto getDetails(Long movieId) {
        JsonNode node = webClient.get()
                .uri(uri -> uri.path("/movie/" + movieId)
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();
        try {
            return mapper.treeToValue(node, MovieDto.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
