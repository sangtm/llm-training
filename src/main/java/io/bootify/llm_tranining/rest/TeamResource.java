package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.TeamDTO;
import io.bootify.llm_tranining.service.TeamService;
import io.bootify.llm_tranining.util.ReferencedException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/teams", produces = MediaType.APPLICATION_JSON_VALUE)
public class TeamResource {

    private final TeamService teamService;

    public TeamResource(final TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public ResponseEntity<List<TeamDTO>> getAllTeams() {
        return ResponseEntity.ok(teamService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> getTeam(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(teamService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createTeam(@RequestBody @Valid final TeamDTO teamDTO) {
        final Integer createdId = teamService.create(teamDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateTeam(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final TeamDTO teamDTO) {
        teamService.update(id, teamDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = teamService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        teamService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
