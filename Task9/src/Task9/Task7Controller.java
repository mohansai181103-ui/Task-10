package Task9;


import org.springframework.web.bind.annotation.*;

import bhub.Task7.Task_7.model.Task7Model;

import java.util.*;

@RestController
@RequestMapping("task")
public class Task7Controller {

	private List<Task7Model> tasks = new ArrayList<Task7Model>();
	private Long counter = 1L;

	// Creating
	@PostMapping
	public Task7Model createTask(@RequestBody Task7Model task) {
		task.setId(counter++);
		tasks.add(task);
		return task;
	}

	// To Read all
	@GetMapping
	public List<Task7Model> getAllTasks() {
		return tasks;
	}

	// To Read by ID
	@GetMapping("/{id}")
	public Task7Model getTaskById(@PathVariable Long id) {
		return tasks.stream().filter(task -> task.getId().equals(id)).findFirst().orElse(null);
	}

	// To Update
	@PutMapping("/{id}")
	public Task7Model updateTask(@PathVariable Long id, @RequestBody Task7Model updatedTask) {
		for (Task7Model task : tasks) {
			if (task.getId().equals(id)) {
				task.setTitle(updatedTask.getTitle());
				task.setDescription(updatedTask.getDescription());
				return task;
			}
		}
		return null;
	}

	// To Delete
	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id) {
		tasks.removeIf(task -> task.getId().equals(id));
		return "Task deleted successfully!";
	}

}
