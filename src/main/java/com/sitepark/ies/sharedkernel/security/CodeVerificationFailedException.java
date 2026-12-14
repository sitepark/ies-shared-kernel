package com.sitepark.ies.sharedkernel.security;

import com.sitepark.ies.sharedkernel.domain.DomainException;
import java.io.Serial;

/** A code could not be verified; {@link #getReason()} says why. */
public class CodeVerificationFailedException extends DomainException {
  @Serial private static final long serialVersionUID = 1L;

  /** Why a code could not be verified. */
  public enum Reason {
    /** The code is wrong; the challenge allows further attempts. */
    INVALID_CODE,
    /**
     * Too many wrong codes: the challenge refuses every code, the right one too, until it expires.
     */
    LOCKED,
    /** The challenge has expired. */
    EXPIRED,
    /** The challenge is unknown, e.g. finished, expired and removed, discarded or lost. */
    NOT_FOUND
  }

  private final Reason reason;

  /** Creates the exception for a wrong code ({@link Reason#INVALID_CODE}). */
  public CodeVerificationFailedException(String message) {
    this(Reason.INVALID_CODE, message);
  }

  /** Creates the exception for a wrong code ({@link Reason#INVALID_CODE}). */
  public CodeVerificationFailedException(String message, Throwable cause) {
    super(message, cause);
    this.reason = Reason.INVALID_CODE;
  }

  public CodeVerificationFailedException(Reason reason, String message) {
    super(message);
    this.reason = reason;
  }

  public Reason getReason() {
    return this.reason;
  }
}
