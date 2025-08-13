package Final.movie_catalogue.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDto {

    public String title;
    public String overview;

    @JsonProperty("release_date")
    public String releaseDate;

    @JsonProperty("poster_path")
    public String posterPath;

    public Long id;

    @JsonProperty("vote_average")
    public Double voteAverage;

    public MovieDto() {
    }

    public MovieDto(String title, String overview, String releaseDate) {
        this.title = title;
        this.overview = overview;
        this.releaseDate = releaseDate;
    }

    // Getters and Setters for all fields

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getVoteAverage() {
        return voteAverage;
    }

    public void setVoteAverage(Double voteAverage) {
        this.voteAverage = voteAverage;
    }

    // Optional: Override toString() for debugging
    @Override
    public String toString() {
        return "MovieDto{" +
                "title='" + title + '\'' +
                ", overview='" + overview + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                ", posterPath='" + posterPath + '\'' +
                ", id=" + id +
                ", voteAverage=" + voteAverage +
                '}';
    }
}
