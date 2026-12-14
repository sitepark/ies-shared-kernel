package com.sitepark.ies.sharedkernel.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import java.time.Instant;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

class CodeVerificationResendTest {

  private static final CodeVerificationChallenge CHALLENGE =
      new CodeVerificationChallenge(
          "challenge-id",
          123456,
          mock(CodeVerificationPayload.class),
          Instant.parse("2025-01-01T10:00:00Z"),
          Instant.parse("2025-01-01T10:15:00Z"),
          0,
          false);

  @Test
  void testChallenge() {
    CodeVerificationResend resend =
        new CodeVerificationResend(CHALLENGE, CodeVerificationResend.Outcome.RESEND);
    assertEquals(CHALLENGE, resend.challenge(), "challenge should match input");
  }

  @Test
  void testOutcome() {
    CodeVerificationResend resend =
        new CodeVerificationResend(CHALLENGE, CodeVerificationResend.Outcome.RESEND);
    assertEquals(
        CodeVerificationResend.Outcome.RESEND, resend.outcome(), "outcome should match input");
  }

  @Test
  void testSendCodeForNew() {
    assertTrue(
        new CodeVerificationResend(CHALLENGE, CodeVerificationResend.Outcome.NEW).sendCode(),
        "the code of a new challenge should be sent");
  }

  @Test
  void testSendCodeForResend() {
    assertTrue(
        new CodeVerificationResend(CHALLENGE, CodeVerificationResend.Outcome.RESEND).sendCode(),
        "the code of a resent challenge should be sent");
  }

  @Test
  void testSendCodeForTooSoon() {
    assertFalse(
        new CodeVerificationResend(CHALLENGE, CodeVerificationResend.Outcome.TOO_SOON).sendCode(),
        "within the cooldown the code should not be sent");
  }

  @SuppressWarnings("NullAway")
  @Test
  void testNullChallenge() {
    assertThrows(
        NullPointerException.class,
        () -> new CodeVerificationResend(null, CodeVerificationResend.Outcome.NEW),
        "challenge should be required");
  }

  @SuppressWarnings("NullAway")
  @Test
  void testNullOutcome() {
    assertThrows(
        NullPointerException.class,
        () -> new CodeVerificationResend(CHALLENGE, null),
        "outcome should be required");
  }

  @Test
  void testEqualsContract() {
    EqualsVerifier.forClass(CodeVerificationResend.class)
        .suppress(nl.jqno.equalsverifier.Warning.NULL_FIELDS)
        .verify();
  }
}
