import com.example.oa.models.Performance;
import com.example.oa.services.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    private final PerformanceService performanceService;

    @Autowired
    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    /**
     * Create a new performance score entry.
     *
     * @param performance The performance score details to create.
     * @return The created performance score.
     */
    @PostMapping("/score")
    public ResponseEntity<Performance> createPerformanceScore(@Valid @RequestBody Performance performance) {
        Performance newPerformance = performanceService.createPerformanceScore(performance);
        return new ResponseEntity<>(newPerformance, HttpStatus.CREATED);
    }

    /**
     * Retrieve a performance score by its id.
     *
     * @param id The id of the performance score to retrieve.
     * @return The found performance score or not found status.
     */
    @GetMapping("/score/{id}")
    public ResponseEntity<Performance> getPerformanceScoreById(@PathVariable Long id) {
        Performance performance = performanceService.getPerformanceScoreById(id);
        return performance != null
                ? new ResponseEntity<>(performance, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Update an existing performance score.
     *
     * @param id          The id of the performance score to update.
     * @param performance The updated performance score details.
     * @return The updated performance score or not found status.
     */
    @PutMapping("/score/{id}")
    public ResponseEntity<Performance> updatePerformanceScore(@PathVariable Long id, @Valid @RequestBody Performance performance) {
        Performance updatedPerformance = performanceService.updatePerformanceScore(id, performance);
        return updatedPerformance != null
                ? new ResponseEntity<>(updatedPerformance, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Delete a performance score by its id.
     *
     * @param id The id of the performance score to delete.
     * @return No content status or not found status.
     */
    @DeleteMapping("/score/{id}")
    public ResponseEntity<Void> deletePerformanceScore(@PathVariable Long id) {
        boolean deleted = performanceService.deletePerformanceScore(id);
        return deleted
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
```

在这段代码中，我们创建了一个`PerformanceController`类，该类包含创建、检索、更新和删除绩效打分条目的接口。每个接口都遵循RESTful原则，并且使用Spring MVC的`@RequestMapping`注解来映射HTTP请求到对应的方法。我们使用`@Autowired`注解注入了`PerformanceService`，该服务负责业务逻辑的实现。

注意，实际开发中，`PerformanceService`和`Performance`类需要预先定义，并且需要配置Spring Data JPA来与MySQL数据库交互。前端部分（HTML, CSS, JavaScript, React/Angular/Vue.js）将需要另外编写，并且通过Ajax调用这些REST API。由于任务描述中没有要求实现前端代码，所以这里没有包含。