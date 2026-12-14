package com.sitepark.ies.sharedkernel.security;

/**
 * Service for managing code-based verification challenges. Supports secure verification processes
 * like newPassword recovery and user registration.
 */
public interface CodeVerificationService {

  /**
   * Initiates a verification challenge for a given payload.
   *
   * @param payload Contains identification information for the verification process
   * @return A challenge with a unique ID and verification code
   * @throws IllegalArgumentException if the payload is invalid
   */
  CodeVerificationChallenge startChallenge(CodeVerificationPayload payload);

  /**
   * Creates a fake verification challenge to prevent user enumeration. Used when no user is found
   * for the given identification.
   *
   * @return A challenge with a fake verification process
   */
  CodeVerificationChallenge createFakeChallenge();

  /**
   * Completes a verification challenge by validating the provided code.
   *
   * @param challengeId Unique identifier of the challenge
   * @param code Verification code to validate
   * @return The original challenge if verification is successful
   * @throws CodeVerificationFailedException if the code is invalid or the challenge cannot be
   *     completed
   */
  CodeVerificationChallenge finishChallenge(String challengeId, int code);

  /**
   * Checks the code of a running challenge like {@link #finishChallenge}, but keeps the challenge
   * running. A wrong code counts as a failed attempt, just as in {@link #finishChallenge}.
   *
   * <p>Use it when something else must be checked after the code and before the challenge is used
   * up, e.g. the new password of a recovery. Call {@link #finishChallenge} once that check passed.
   * Checks that depend on the payload must only run after this method, so that a wrong code never
   * tells whether the challenge is a real or a fake one.
   *
   * @param challengeId Unique identifier of the challenge
   * @param code Verification code to validate
   * @return The running challenge if the code is correct
   * @throws CodeVerificationFailedException if the code is invalid or the challenge cannot be
   *     completed, with the same reasons as {@link #finishChallenge}
   */
  CodeVerificationChallenge verifyChallenge(String challengeId, int code);

  /**
   * Discards a running challenge, e.g. because its code could not be sent. The next {@link
   * #startChallenge} for its payload then starts a new challenge whose code is to be sent, instead
   * of returning the running one. Does nothing for an unknown, finished or expired challenge.
   *
   * @param challengeId Unique identifier of the challenge
   */
  void discardChallenge(String challengeId);
}
