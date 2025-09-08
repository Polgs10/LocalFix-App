package backend.polgs.LocalFix.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.service.GuildService;

@RestController
@RequestMapping("/api/guilds")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class GuildController {

    private final GuildService guildService;

    public GuildController(GuildService guildService) {
        this.guildService = guildService;
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<String>>> getCategories() {

        return ResponseEntity.ok(this.guildService.getAllGuilds());
    }
}
