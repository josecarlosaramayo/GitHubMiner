package aiss.githubminer.controller;

import aiss.githubminer.model.Project;
import aiss.githubminer.service.GitHubMinerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import aiss.githubminer.model.githubapi.repo.GitHubRepo;


@RestController
@RequestMapping("/github")
@Tag(name = "GitHub Miner", description = "Endpoints para minar datos de GitHub y enviarlos a GitMiner")
public class GitHubMinerController {

    @Autowired
    private final GitHubMinerService gitHubMinerService;

    public GitHubMinerController(GitHubMinerService gitHubMinerService) {
        this.gitHubMinerService = gitHubMinerService;
    }

    @Operation(
            summary = "Obtener datos crudos de un repositorio de GitHub",
            description = "Realiza una llamada GET directa a la API de GitHub para obtener datos de un repositorio (sin transformar ni enviar a GitMiner).",
            tags = { "get" }
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Datos obtenidos exitosamente (formato API GitHub)", content = { @Content(schema = @Schema(implementation = GitHubRepo.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "404", description="Repositorio no encontrado en GitHub", content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "500", description="Error interno al llamar a la API de GitHub", content = { @Content(schema = @Schema()) })
    })
    @GetMapping("/{owner}/{repo}")
    public GitHubRepo getRepositoryDataFromGitHub(
            @Parameter(description = "Propietario del repositorio en GitHub") @PathVariable String owner,
            @Parameter(description = "Nombre del repositorio en GitHub") @PathVariable String repo
    ) {

        return gitHubMinerService.getRawRepositoryData(owner, repo);
    }


    @Operation(
            summary = "Minar datos de un repositorio de GitHub y enviarlos a GitMiner",
            description = "Realiza llamadas a la API de GitHub para obtener datos de un repositorio, los transforma al modelo común y los envía a la API de GitMiner.",
            tags = { "post" }
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Datos minados y enviados exitosamente", content = { @Content(schema = @Schema(implementation = Project.class), mediaType = "application/json") }),
            @ApiResponse(responseCode = "400", description="Solicitud inválida (ej. parámetros faltantes)", content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "404", description="Repositorio no encontrado en GitHub", content = { @Content(schema = @Schema()) }),
            @ApiResponse(responseCode = "500", description="Error interno durante la minería, transformación o envío a GitMiner", content = { @Content(schema = @Schema()) })
    })
    @PostMapping("/{owner}/{repo}")
    @ResponseStatus(HttpStatus.CREATED)
    public Project mineAndSendRepositoryData(
            @Parameter(description = "Propietario del repositorio en GitHub") @PathVariable String owner,
            @Parameter(description = "Nombre del repositorio en GitHub") @PathVariable String repo,
            @Parameter(description = "Número máximo de commits a obtener") @RequestParam(required = false, defaultValue = "10") Integer maxCommits,
            @Parameter(description = "Número máximo de issues a obtener") @RequestParam(required = false, defaultValue = "10") Integer maxIssues,
            @Parameter(description = "Número máximo de comentarios por issue a obtener") @RequestParam(required = false, defaultValue = "10") Integer maxComments,
            @Parameter(description = "Número máximo de páginas") @RequestParam(required = false) Integer maxPages

    ) {
        if (maxPages != null) {
            if (maxCommits == 10) maxCommits = 1; 
            if (maxIssues == 10) maxIssues = 1;   
            if (maxComments == 10) maxComments = 1; 
        }

        return gitHubMinerService.mineRepository(owner, repo, maxCommits, maxIssues, maxComments);
    }
}
