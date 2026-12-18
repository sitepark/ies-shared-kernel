package com.sitepark.ies.sharedkernel.email;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;
import org.junit.jupiter.api.Test;

class SystemEmailSenderTest {

  private static final EmailAddress FROM =
      EmailAddress.builder().name("InfoSite").address("no-reply@example.com").build();
  private static final EmailAddress REPLY_TO =
      EmailAddress.builder().address("support@example.com").build();

  @Test
  void testEquals() {
    EqualsVerifier.forClass(SystemEmailSender.class).suppress(Warning.NULL_FIELDS).verify();
  }

  @Test
  void testFromAndReplyTo() {
    SystemEmailSender sender = new SystemEmailSender(FROM, REPLY_TO);
    assertEquals(REPLY_TO, sender.replyTo(), "unexpected replyTo");
  }

  @Test
  void testWithoutReplyTo() {
    SystemEmailSender sender = new SystemEmailSender(FROM);
    assertNull(sender.replyTo(), "replyTo should be null");
  }

  @Test
  void testNullFrom() {
    assertThrows(
        NullPointerException.class,
        () -> new SystemEmailSender(null, REPLY_TO),
        "from should not be null");
  }
}
