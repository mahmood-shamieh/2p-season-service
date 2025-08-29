package agency.twoPdigital.vod.models;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Builder
@Setter
@Getter
public class ShowModel {

    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotBlank(message = "Media URL is mandatory")
    @Size(max = 255, message = "Media URL cannot exceed 255 characters")
    @Pattern(regexp = "^(http|https)://.*$", message = "Media URL must be valid")
    private String mediaUrl;

    @NotNull(message = "Release date is required")
    @PastOrPresent(message = "Release date cannot be in the future")
    private LocalDate releaseDate;

    @NotNull(message = "Activated flag is required")
    private Boolean activated ;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
