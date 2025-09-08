package backend.polgs.LocalFix.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import backend.polgs.LocalFix.domain.repository.GuildRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.service.GuildService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuildServiceImpl implements GuildService{

    private final GuildRepository guildRepository;

    @Override
    public ApiResponse<List<String>> getAllGuilds() {

        List<String> categoryNames = this.guildRepository.findAll()
            .stream()
            .map(guild -> guild.getName())
            .distinct()
            .toList();

        ApiResponse<List<String>> response = new ApiResponse<>(categoryNames, "Categorías cargadas correctamente", HttpStatus.OK.value());
        
        return response;
    }

}
