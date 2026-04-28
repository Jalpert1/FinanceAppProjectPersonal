package teamproject.llmPage;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import teamproject.loan.Loan;
import teamproject.loan.LoanRepository;

public class JSONConverter {
	Object raw;
//when an instance is created, some data type must be passed to it
	public JSONConverter(LoanRepository repository) {
		raw = repository.getAll();
	}
	public String getJSON() throws JsonProcessingException {
		String dataJSON;
		ObjectMapper om = new ObjectMapper();
		om.registerModule(new JavaTimeModule());
		ObjectWriter ow = om.writer().withDefaultPrettyPrinter();
		dataJSON = ow.writeValueAsString(raw);
		return dataJSON;
	}
}