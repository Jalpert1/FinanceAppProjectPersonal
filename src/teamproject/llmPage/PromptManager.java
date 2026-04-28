package teamproject.llmPage;

public class PromptManager {
	private String question;
	private String dataJSON;
	private String currentResponse;
	public PromptManager(String question, String dataJSON) {
		this.question = question;
		this.dataJSON = dataJSON;
		openDialogue();
	}
	private void openDialogue() {
		System.out.println(question);
		System.out.println(dataJSON);
	}
	public String getResponse() {
		return this.currentResponse;
	}
	public String reply(String reply) {
		return this.currentResponse;
	}
}
