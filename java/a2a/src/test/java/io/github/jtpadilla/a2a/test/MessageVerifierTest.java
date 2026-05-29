package io.github.jtpadilla.a2a.test;

import com.google.lf.a2a.v1.Message;
import com.google.lf.a2a.v1.Part;
import com.google.lf.a2a.v1.Role;
import io.github.jtpadilla.a2a.common.verifier.A2AVerifier;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

/**
 * Verifica la validacion de los campos REQUIRED de {@link Message}
 * (message_id, role y parts) realizada por el verificador del protocolo.
 */
public class MessageVerifierTest {

    private static Message.Builder validMessageBuilder() {
        return Message.newBuilder()
                .setMessageId("msg-001")
                .setRole(Role.ROLE_USER)
                .addParts(Part.newBuilder().setText("hola"));
    }

    @Test
    public void validMessagePasses() {
        final Message msg = validMessageBuilder().build();
        final Message verified = A2AVerifier.verify(msg);
        assertEquals("msg-001", verified.getMessageId());
        assertEquals(Role.ROLE_USER, verified.getRole());
        assertEquals(1, verified.getPartsCount());
    }

    @Test
    public void blankMessageIdFails() {
        final Message msg = validMessageBuilder().setMessageId("").build();
        assertThrows(IllegalArgumentException.class, () -> A2AVerifier.verify(msg));
    }

    @Test
    public void unspecifiedRoleFails() {
        final Message msg = validMessageBuilder().setRole(Role.ROLE_UNSPECIFIED).build();
        assertThrows(IllegalArgumentException.class, () -> A2AVerifier.verify(msg));
    }

    @Test
    public void emptyPartsFails() {
        final Message msg = Message.newBuilder()
                .setMessageId("msg-001")
                .setRole(Role.ROLE_USER)
                .build();
        assertThrows(IllegalArgumentException.class, () -> A2AVerifier.verify(msg));
    }

    @Test
    public void optionalFieldsArePreserved() {
        final Message msg = validMessageBuilder()
                .setContextId("ctx-001")
                .setTaskId("task-001")
                .build();
        final Message verified = A2AVerifier.verify(msg);
        assertEquals("ctx-001", verified.getContextId());
        assertEquals("task-001", verified.getTaskId());
    }

}
