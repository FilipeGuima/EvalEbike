package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.services.WorkshopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
public class WorkshopsControllerUnitTest {
    @Autowired
    private WorkshopsController sut;

    @MockitoBean
    private WorkshopService workshopService;



}
