package com.sitepark.ies.sharedkernel.email;

import java.util.Optional;

/** Provides the {@link SystemEmailSender} of the installation. */
@FunctionalInterface
public interface SystemEmailSenderProvider {

  /**
   * Returns the sender of the e-mails the installation sends itself.
   *
   * @return the sender; empty if {@code email.from} is not configured or invalid, in which case no
   *     such e-mail can be sent
   */
  Optional<SystemEmailSender> get();
}
