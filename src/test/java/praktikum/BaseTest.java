package praktikum;

import org.junit.After;
import org.junit.Before;

public class BaseTest {
    protected ApiSteps apiSteps;
    protected String accessToken;

    @Before
    public void setUp() {
        apiSteps = new ApiSteps();
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            apiSteps.deleteUser(accessToken);
        }
    }
}