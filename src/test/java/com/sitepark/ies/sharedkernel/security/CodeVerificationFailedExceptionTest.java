package com.sitepark.ies.sharedkernel.security;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CodeVerificationFailedExceptionTest {

  @Test
  void testReason() {
    assertEquals(
        CodeVerificationFailedException.Reason.LOCKED,
        new CodeVerificationFailedException(CodeVerificationFailedException.Reason.LOCKED, "x")
            .getReason(),
        "the reason should be kept");
  }

  @Test
  void testDefaultReasonIsInvalidCode() {
    assertEquals(
        CodeVerificationFailedException.Reason.INVALID_CODE,
        new CodeVerificationFailedException("x").getReason(),
        "without a reason the code is wrong");
  }

  @Test
  void testDefaultReasonWithCauseIsInvalidCode() {
    assertEquals(
        CodeVerificationFailedException.Reason.INVALID_CODE,
        new CodeVerificationFailedException("x", new IllegalStateException()).getReason(),
        "without a reason the code is wrong");
  }
}
