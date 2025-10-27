import com.example.oa.models.Project;
import com.example.oa.services.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * ProjectController is responsible for handling requests related to project management.
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Retrieve all projects.
     * 
     * @return ResponseEntity with a list of projects
     */
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.findAll();
        return ResponseEntity.ok(projects);
    }

    /**
     * Retrieve a specific project by its ID.
     * 
     * @param id The ID of the project to retrieve
     * @return ResponseEntity with the project details or not found status
     */
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        Project project = projectService.findById(id);
        if (project == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(project);
    }

    /**
     * Create a new project.
     * 
     * @param project The project details to create
     * @return ResponseEntity with the created project or bad request status
     */
    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
        Project newProject = projectService.save(project);
        return ResponseEntity.ok(newProject);
    }

    /**
     * Update an existing project.
     * 
     * @param id The ID of the project to update
     * @param project The updated project details
     * @return ResponseEntity with the updated project or not found status
     */
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @Valid @RequestBody Project project) {
        Project existingProject = projectService.findById(id);
        if (existingProject == null) {
            return ResponseEntity.notFound().build();
        }
        existingProject.setName(project.getName());
        existingProject.setDescription(project.getDescription());
        Project updatedProject = projectService.save(existingProject);
        return ResponseEntity.ok(updatedProject);
    }

    /**
     * Delete a project by its ID.
     * 
     * @param id The ID of the project to delete
     * @return ResponseEntity with no content or not found status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        Project project = projectService.findById(id);
        if (project == null) {
            return ResponseEntity.notFound().build();
        }
        projectService.delete(project);
        return ResponseEntity.noContent().build();
    }
}
```

In this code, `ProjectController` is a Spring MVC controller that handles HTTP requests related to project management. It uses `ProjectService` to interact with the service layer which further interacts with the repository layer to perform CRUD operations on `Project` entities. This controller assumes that `ProjectService` and other necessary components like `ProjectRepository` are properly implemented and injected.