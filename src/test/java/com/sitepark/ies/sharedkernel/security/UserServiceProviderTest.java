package com.sitepark.ies.sharedkernel.security;

import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

class UserServiceProviderTest {

  @Test
  void testChangePasswordHashUpgradesHashByDefault() {
    UserServiceProvider provider = mock(UserServiceProvider.class, CALLS_REAL_METHODS);

    provider.changePasswordHash("1", "hash");

    verify(provider).upgradePasswordHash("1", "hash");
  }
}
