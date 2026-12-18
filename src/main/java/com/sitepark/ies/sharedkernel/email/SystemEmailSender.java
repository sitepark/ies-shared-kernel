package com.sitepark.ies.sharedkernel.email;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Sender of the e-mails the installation sends itself, for example login codes, password recovery,
 * notifications about security changes or reports of scheduled tasks. It is configured with the
 * properties {@code email.from} and {@code email.replyTo}, each in the form {@code Name
 * <address>} or {@code address}.
 *
 * <p>E-mails that websites send (for example {@code webAccount.*}) use the sender of their own
 * configuration instead.
 *
 * @param from address the e-mails are sent from
 * @param replyTo address replies go to; {@code null} if replies go to {@code from}
 */
public record SystemEmailSender(EmailAddress from, @Nullable EmailAddress replyTo) {

  public SystemEmailSender {
    Objects.requireNonNull(from, "from must not be null");
  }

  /** Creates a sender whose replies go to {@code from}. */
  public SystemEmailSender(EmailAddress from) {
    this(from, null);
  }
}
