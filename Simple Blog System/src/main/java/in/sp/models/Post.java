package in.sp.models;

public class Post {
    private int id;
    private String title;
    private String content;
    private String date;   
    
    public Post(){
    	
    }
    public Post(String title, String content, int userId) {
        this.title = title;
        this.content = content;
        this.userId = userId;
    }
    
    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	private int userId;    

   
}
