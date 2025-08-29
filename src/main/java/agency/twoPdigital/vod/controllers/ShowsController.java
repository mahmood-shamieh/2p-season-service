package agency.twoPdigital.vod.controllers;

import agency.twoPdigital.vod.excpetions.CreateShowException;
import agency.twoPdigital.vod.excpetions.NotFoundException;
import agency.twoPdigital.vod.excpetions.UpdateShowException;
import agency.twoPdigital.vod.models.ApiResponse;
import agency.twoPdigital.vod.models.PageModel;
import agency.twoPdigital.vod.models.ShowModel;
import agency.twoPdigital.vod.services.ShowsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shows")
@AllArgsConstructor
@Tag(name = "Shows API", description = "Manage shows (create, update, fetch, search)")
public class ShowsController {
    private final ShowsService showsService;

    @Operation(summary = "Create a new show", description = "Creates a new show in the database")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Show created",
            content = @Content(schema = @Schema(implementation = ShowModel.class)))
    @PostMapping(value = "/create")
    public ResponseEntity<ApiResponse<ShowModel>> createNewShow(
            @RequestBody @Valid ShowModel showModel) throws CreateShowException {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<ShowModel>builder()
                        .body(showsService.createNewShow(showModel))
                        .statusCode(HttpStatus.CREATED.value())
                        .message("Created")
                        .build()
        );
    }

    @Operation(summary = "Update a show", description = "Updates details of an existing show by ID")
    @PutMapping(value = "/update/{id}")
    public ResponseEntity<ApiResponse<ShowModel>> updateShow(
            @RequestBody @Valid ShowModel showModel,
            @PathVariable(name = "id") Long id) throws NotFoundException, UpdateShowException {
        return ResponseEntity.ok(ApiResponse.<ShowModel>builder()
                .body(showsService.updateShow(id, showModel))
                .statusCode(HttpStatus.OK.value())
                .message("Updated")
                .build());
    }

    @Operation(summary = "Get show details", description = "Fetch details of a show by ID")
    @GetMapping(value = "/{id}")
    public ResponseEntity<ApiResponse<ShowModel>> getShowDetails(
            @PathVariable(name = "id") Long id) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<ShowModel>builder()
                .body(showsService.getShowDetails(id))
                .statusCode(HttpStatus.OK.value())
                .message("Success")
                .build());
    }

    @Operation(summary = "Search shows with pagination",
            description = "Search shows by phrase with pagination support")
    @GetMapping(value = "/search/{page}")
    public ResponseEntity<ApiResponse<PageModel<ShowModel>>> getAllShowsWithSearchAndPagination(
            @PathVariable(name = "page") int page,
            @RequestParam(name = "searchPhrase", defaultValue = "") String searchPhrase,
            @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.<PageModel<ShowModel>>builder()
                .body(showsService.getAllShowsWithSearchAndPagination(searchPhrase, page, size))
                .statusCode(HttpStatus.OK.value())
                .message("Success")
                .build());
    }

    @Operation(summary = "Get all shows", description = "Fetch all shows from the database")
    @GetMapping(value = "/getAll")
    public ResponseEntity<ApiResponse<List<ShowModel>>> getAllShows() throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.<List<ShowModel>>builder()
                .body(showsService.getAllShows())
                .statusCode(HttpStatus.OK.value())
                .message("Success")
                .build());
    }
}