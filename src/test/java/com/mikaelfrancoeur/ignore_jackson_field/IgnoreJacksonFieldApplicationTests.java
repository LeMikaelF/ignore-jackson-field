package com.mikaelfrancoeur.ignore_jackson_field;

import com.mikaelfrancoeur.ignore_jackson_field.person.PersonController;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.MockMvcAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(controllers = PersonController.class)
@RequiredArgsConstructor(onConstructor_ = @Autowired)
class IgnoreJacksonFieldApplicationTests {

    private final MockMvc mockMvc;

    @Test
    void getPerson_returnsFullPerson() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/person"))
                .andExpect(content().json(/* language=JSON */ """
                        {
                          "dateOfBirth" : "1945-01-01",
                          "name" : "Ti-Mé Paré",
                          "address" : "123 rue Larue"
                        }
                        """, JsonCompareMode.STRICT));
    }

    @Test
    void getPersonalForExternal_returnsPersonWithoutDOB() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/personExternal"))
                .andExpect(content().json(/* language=JSON */ """
                        {
                          "name" : "Ti-Mé Paré",
                          "address" : "123 rue Larue"
                        }
                        """, JsonCompareMode.STRICT));
    }

}
