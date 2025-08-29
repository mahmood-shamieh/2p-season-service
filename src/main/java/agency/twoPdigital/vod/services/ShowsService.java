package agency.twoPdigital.vod.services;

import agency.twoPdigital.vod.entities.ShowEntity;
import agency.twoPdigital.vod.excpetions.CreateShowException;
import agency.twoPdigital.vod.excpetions.NotFoundException;
import agency.twoPdigital.vod.excpetions.UpdateShowException;
import agency.twoPdigital.vod.models.PageModel;
import agency.twoPdigital.vod.models.ShowModel;
import agency.twoPdigital.vod.repos.ShowRepo;
import agency.twoPdigital.vod.mappers.ShowMapper;
import lombok.AllArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ShowsService {
    private final ShowRepo showRepo;
    private final ShowMapper showMapper;

    public ShowModel createNewShow(ShowModel showModel) throws CreateShowException {
        ShowEntity entity = showMapper.toEntity(showModel);
        ShowEntity addedEntity;
        try {
            addedEntity = showRepo.save(entity);
        } catch (Exception e) {
            throw new CreateShowException();
        }
        return showMapper.toModel(addedEntity);
    }

    public ShowModel getShowDetails(Long id) throws NotFoundException {
        ShowEntity showEntity = showRepo.findById(id).orElseThrow(NotFoundException::new);
        return showMapper.toModel(showEntity);
    }

    public List<ShowModel> getAllShows() {
        return showRepo.findAll().stream()
                .map(showMapper::toModel)
                .toList();

    }

    public PageModel<ShowModel> getAllShowsWithSearchAndPagination(String searchWord, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<ShowEntity> showsPage = showRepo
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        searchWord, searchWord, pageable
                );
        return showMapper.toPageModel(showsPage.map(showMapper::toModel));

    }

    public ShowModel updateShow(Long id, ShowModel showModel) throws NotFoundException, UpdateShowException {
        ShowEntity existingEntity = showRepo.findById(id)
                .orElseThrow(NotFoundException::new);
        showModel.setId(existingEntity.getId());
        ShowEntity updatedEntity;
        try {
            updatedEntity = showRepo.save(showMapper.toEntity(showModel));
        } catch (Exception e) {
            throw new UpdateShowException(e);
        }
        return showMapper.toModel(updatedEntity);
    }
}
