package be.kdg.evalebike.controllers.api;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import be.kdg.evalebike.TestHelper;
import be.kdg.evalebike.domain.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;


@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class WorkshopsControllerUnitTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    private User workshopOwner;
    private User admin;

    @BeforeEach
    void setUp() {
        admin = testHelper.createAdmin("Bob", "Admin","admin@kdg.be", "admin123");
        workshopOwner = testHelper.createWorkshopOwner("Tom", "WorkshopOwner","workshopowner@kdg.be", "owner123");
    }

    @Test
    @WithUserDetails(value = "admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBadRequestWhenOwnerNotFound() throws Exception {
        // Act
        mockMvc.perform(post("/api/workshops")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                         {
                                            "name": "My Workshop",
                                            "location": "Antwerp",
                                            "ownerId": 5
                                        }
                                        """)
                .with(csrf()))
                // Assert
                .andDo(print())
                .andExpect(status().isBadRequest());

    }

    @Test
    @WithUserDetails(value = "workshopowner@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldReturnBadRequestWhenUserIsNotAdmin() throws Exception {

        // Act
        mockMvc.perform(post("/api/workshops")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                         {
                                            "name": "My Workshop",
                                            "location": "Antwerp",
                                            "ownerId": <workshopOwner>
                                        }
                                        """.replaceAll("<workshopOwner>", String.valueOf(workshopOwner.getUserId())))
                        .with(csrf()))
                // Assert
                .andDo(print())
                .andExpect(status().isBadRequest());

    }

    @Test
    @WithUserDetails(value = "admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldCreate() throws Exception {

        // Act
        mockMvc.perform(post("/api/workshops")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                         {
                                            "name": "My Workshop",
                                            "location": "Antwerp",
                                            "ownerId": <workshopOwner>
                                        }
                                        """.replaceAll("<workshopOwner>", String.valueOf(workshopOwner.getUserId())))
                        .with(csrf()))
                // Assert
                .andDo(print())
                .andExpect(status().isCreated());

    }


    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }
}