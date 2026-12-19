import java.util.*;

public class Lecturer extends ResearchAssociate {

	public Collection<Course> teaches = new ArrayList<>();

	public Collection<Course> getTeaches() {
		return teaches;
	}

	public void setTeaches(Collection<Course> teaches) {
		this.teaches = teaches;
	}

	public float getTotalHours() {
		float total = 0.0f;
		for (Course course : teaches) {
			total += course.hours;
		}
		return total;
	}

	@Override
	public String toString() {
		return "Lecturer{" +
				"ssNo=" + ssNo +
				", name='" + name + '\'' +
				", email='" + email + '\'' +
				", fieldOfStudy='" + fieldOfStudy + '\'' +
				", totalHours=" + getTotalHours() +
				'}';
	}
}