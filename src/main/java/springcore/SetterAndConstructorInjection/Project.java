package springcore.SetterAndConstructorInjection;

public class Project {

	private String projectName;
	private String duration;
	private Manager manager;
	public Project() {
		super();
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public Manager getManager() {
		return manager;
	}
	public void setManager(Manager manager) {
		this.manager = manager;
	}
	@Override
	public String toString() {
		return "Project [projectName=" + projectName + ", duration=" + duration + ", manager=" + manager + "]";
	}
	
	
}
