package agency.twoPdigital.vod.controller;


import agency.twoPdigital.vod.controllers.ShowsController;
import agency.twoPdigital.vod.excpetions.CreateShowException;
import agency.twoPdigital.vod.excpetions.NotFoundException;
import agency.twoPdigital.vod.excpetions.UpdateShowException;
import agency.twoPdigital.vod.models.ApiResponse;
import agency.twoPdigital.vod.models.PageModel;
import agency.twoPdigital.vod.models.ShowModel;
import agency.twoPdigital.vod.services.ShowsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ShowsControllerTest {

    @Mock
    private ShowsService showsService;

    @InjectMocks
    private ShowsController showsController;

    private ShowModel sampleShow;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleShow = ShowModel.builder()
                .id(1L)
                .title("Sample Show")
                .description("Sample Description")
                .build();
    }

    @Test
    void testCreateNewShow() throws CreateShowException {
        when(showsService.createNewShow(sampleShow)).thenReturn(sampleShow);

        ResponseEntity<ApiResponse<ShowModel>> response = showsController.createNewShow(sampleShow);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals("Sample Show", response.getBody().getBody().getTitle());
        verify(showsService, times(1)).createNewShow(sampleShow);
    }

    @Test
    void testUpdateShow() throws NotFoundException, UpdateShowException {
        when(showsService.updateShow(1L, sampleShow)).thenReturn(sampleShow);

        ResponseEntity<ApiResponse<ShowModel>> response = showsController.updateShow(sampleShow, 1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Sample Show", response.getBody().getBody().getTitle());
        verify(showsService, times(1)).updateShow(1L, sampleShow);
    }

    @Test
    void testGetShowDetails() throws NotFoundException {
        when(showsService.getShowDetails(1L)).thenReturn(sampleShow);

        ResponseEntity<ApiResponse<ShowModel>> response = showsController.getShowDetails(1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Sample Show", response.getBody().getBody().getTitle());
        verify(showsService, times(1)).getShowDetails(1L);
    }

    @Test
    void testGetAllShowsWithSearchAndPagination() {
        PageModel<ShowModel> pageModel = PageModel.<ShowModel>builder().content(List.of(sampleShow)).build();
        when(showsService.getAllShowsWithSearchAndPagination("", 0, 10)).thenReturn(pageModel);

        ResponseEntity<ApiResponse<PageModel<ShowModel>>> response =
                showsController.getAllShowsWithSearchAndPagination(0, "", 10);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getBody().getContent().size());
        verify(showsService, times(1)).getAllShowsWithSearchAndPagination("", 0, 10);
    }

    @Test
    void testGetAllShows() throws NotFoundException {
        when(showsService.getAllShows()).thenReturn(List.of(sampleShow));

        ResponseEntity<ApiResponse<List<ShowModel>>> response = showsController.getAllShows();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getBody().size());
        verify(showsService, times(1)).getAllShows();
    }
}

