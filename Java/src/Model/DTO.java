package Model;

public class DTO {
	private String ex;
	private String type;
	private String name;
	
	public DTO(String name) {
		this.name = name;
	}
	
	public DTO() {
	}
	
	public DTO(String ex, String type, String name) {
		super();
		this.ex = ex;
		this.type = type;
		this.name = name;
	}


	public String getEx() {
		return ex;
	}


	public void setEx(String ex) {
		this.ex = ex;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	
	
}
