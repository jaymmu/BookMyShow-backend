package com.jay.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor


public class MovieDto {
    private Long id;
    private String Title;
    private String description;
    private String language;
    private String genre;
    private Integer DurationMin;
    private String releaseDate;
    private String PosterURL;

}
