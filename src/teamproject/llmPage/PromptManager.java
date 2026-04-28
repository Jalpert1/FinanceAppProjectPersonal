package teamproject.llmPage;

import com.google.genai.Chat;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class PromptManager {
	private String question;
	private String dataJSON;
	private String currentResponse;
	private Chat chatSession;
	private static final String GEMINI_MODEL = "gemini-3.1-flash-lite-preview";
	public PromptManager(String question, String dataJSON) {
		this.question = question;
		this.dataJSON = dataJSON;
		openDialogue();
	}
	private void openDialogue() {
		String prompt = buildPrompt();
		Client client = new Client();
	    this.chatSession = client.chats.create(GEMINI_MODEL);
	    GenerateContentResponse response = chatSession.sendMessage(prompt);
	    currentResponse = response.text();
	}
	private String buildPrompt() {
		String prompt = "You are a financial advisor. A user will give you a question or request for you to answer, which will be prefaced by USER_REQUEST. Base your answer off of the user's financial information, which will be given to you in json format and prefaced by USER_DATA.\n" + "USER_REQUEST: " + question + "\nUSER_DATA: " + dataJSON;
		System.out.println(prompt);
		return prompt;
	}
	public String getResponse() {
		return this.currentResponse;
	}
	public String reply(String reply) {
		GenerateContentResponse response = chatSession.sendMessage(reply);
		currentResponse = response.text();
		return this.currentResponse;
	}
}
