package backend.polgs.LocalFix.service;

import java.util.List;

import backend.polgs.LocalFix.model.ApiResponse;

public interface GuildService {

    ApiResponse<List<String>> getAllGuilds();
}
