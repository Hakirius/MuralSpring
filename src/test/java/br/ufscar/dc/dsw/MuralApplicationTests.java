package br.ufscar.dc.dsw;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MuralApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void cadastroIsPublic() throws Exception {
		mockMvc.perform(get("/cadastro"))
				.andExpect(status().isOk());
	}

	@Test
	@WithMockUser
	void rendersAuthenticatedPages() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk());
		mockMvc.perform(get("/postar"))
				.andExpect(status().isOk());
		mockMvc.perform(get("/mensagens"))
				.andExpect(status().isOk());
	}

}
