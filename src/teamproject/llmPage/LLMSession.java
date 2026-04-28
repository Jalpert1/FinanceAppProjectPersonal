package teamproject.llmPage;

public class LLMSession {
	private static LLMSession instance;
	private PromptManager promptManager;
	
	private LLMSession() {
	}

	public static synchronized LLMSession getInstance() {
		if (instance == null)
			instance = new LLMSession();
		return instance;
	}
	
	public void setPromptManager(String question, String dataJSON) {
		promptManager = new PromptManager(question, dataJSON);
	}
	
	public PromptManager getPromptManager() {
		return this.promptManager;
	}
}
