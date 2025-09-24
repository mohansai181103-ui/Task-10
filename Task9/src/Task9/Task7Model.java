package Task9;


public class Task7Model {

	private Long id;
	private String title;
	private String description;

	public Task7Model() {
	}

	public Task7Model(Long id, String title, String description) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Task7Model [id=" + id + ", title=" + title + ", description=" + description + "]";
	}

}
