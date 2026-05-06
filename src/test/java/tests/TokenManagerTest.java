package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import utils.TokenManager;

public class TokenManagerTest {

    @Test
    public void validateTokenGeneration() {

        String token = TokenManager.getToken();

        System.out.println("Generated Token: " + token);

        Assert.assertNotNull(token);
    }
}