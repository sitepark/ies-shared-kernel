package com.sitepark.ies.sharedkernel.security;

import java.util.Objects;

/**
 * The answer of {@link CodeVerificationService#resendChallenge}: the challenge of the payload and
 * whether its code is to be sent.
 *
 * @param challenge the challenge to confirm
 * @param outcome whether the code of the challenge is to be sent
 */
public record CodeVerificationResend(CodeVerificationChallenge challenge, Outcome outcome) {

  /** Whether the code of the challenge is to be sent. */
  public enum Outcome {
    /** No challenge was running: a new one was started; send its code. */
    NEW,
    /** The running challenge; send its code again. */
    RESEND,
    /** The running challenge; its code was sent less than the cooldown ago, do not send. */
    TOO_SOON
  }

  public CodeVerificationResend {
    Objects.requireNonNull(challenge, "challenge cannot be null");
    Objects.requireNonNull(outcome, "outcome cannot be null");
  }

  /** {@code true} if the code of the challenge is to be sent. */
  public boolean sendCode() {
    return this.outcome != Outcome.TOO_SOON;
  }
}
