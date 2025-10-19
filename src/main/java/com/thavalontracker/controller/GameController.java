package com.thavalontracker.controller;

import com.thavalontracker.model.Mission;
import com.thavalontracker.service.GameService;
import com.thavalontracker.service.DeductionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class GameController {

    private final GameService gameService;
    private final DeductionService deductionService;

    public GameController(GameService gameService, DeductionService deductionService) {
        this.gameService = gameService;
        this.deductionService = deductionService;
    }

    /**
     * Landing page — setup form for a new game
     */
    @GetMapping("/")
    public String setupForm(Model model) {
        model.addAttribute("playerCount", 5); // default
        return "setup";
    }

    /**
     * Start a new game
     */
    @PostMapping("/start")
    public String startGame(@RequestParam int playerCount,
                            @RequestParam List<String> names) {
        if (names == null || names.isEmpty() || playerCount != names.size()) {
            return "redirect:/?error=invalid_names";
        }
        gameService.startGame(names);
        return "redirect:/mission";
    }

    @GetMapping("/mission")
    public String missionPage(Model model) {
        int questNumber = gameService.getMissions().size() + 1;
        int requiredTeamSize = gameService.getRequiredTeamSize(questNumber);
        model.addAttribute("players", gameService.getPlayers());
        model.addAttribute("missions", gameService.getMissions());
        model.addAttribute("mission", new Mission());
        model.addAttribute("deductions", deductionService.generateReport(gameService.getPlayers()));
        model.addAttribute("requiredTeamSize", requiredTeamSize);
        return "mission";
    }

    /**
     * Add new mission result
     */
    @PostMapping("/mission")
    public String addMission(@ModelAttribute Mission mission, HttpServletRequest request) {
        if (mission == null || mission.getTeam() == null) {
            return "redirect:/mission?error=invalid_mission";
        }
        // Parse votes from request
        Map<String, Boolean> votes = new HashMap<>();
        for (String param : request.getParameterMap().keySet()) {
            if (param.startsWith("vote_")) {
                String player = param.substring(5);
                String value = request.getParameter(param);
                votes.put(player, "approve".equals(value));
            }
        }
        // Parse mission result from form
        String result = request.getParameter("result");
        mission.setMissionSuccess("success".equals(result));

        // Parse reversal card played
        String reversal = request.getParameter("reversal");
        mission.setReversalPlayed("true".equals(reversal));

        mission.setVotes(votes);
        gameService.addMission(mission);
        return "redirect:/summary";
    }

    @GetMapping("/summary")
    public String summaryPage(Model model) {
        model.addAttribute("players", gameService.getPlayers());
        model.addAttribute("missions", gameService.getMissions());
        DeductionService.DeductionReport report = deductionService.generateReport(gameService.getPlayers());
        List<String> deductionStrings = new ArrayList<>();
        deductionStrings.add("Likely Evil: " + (report.evilPlayers.isEmpty() ? "None" : String.join(", ", report.evilPlayers)));
        deductionStrings.add("Likely Good: " + (report.goodPlayers.isEmpty() ? "None" : String.join(", ", report.goodPlayers)));
        deductionStrings.add("Likely Merlin: " + (report.merlin == null ? "Unknown" : report.merlin));
        model.addAttribute("deductions", deductionStrings);
        return "summary";
    }

    /**
     * Restart game
     */
    @GetMapping("/reset")
    public String resetGame() {
        gameService.resetGame();
        return "redirect:/";
    }
}
