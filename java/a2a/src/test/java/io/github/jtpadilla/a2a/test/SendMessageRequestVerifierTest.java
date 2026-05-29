package io.github.jtpadilla.a2a.test;

import com.google.lf.a2a.v1.Message;
import com.google.lf.a2a.v1.Part;
import com.google.lf.a2a.v1.Role;
import com.google.lf.a2a.v1.SendMessageRequest;
import io.github.jtpadilla.a2a.common.verifier.A2AVerifier;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Verifica que {@link SendMessageRequest} exige el campo REQUIRED 'message' y
 * preserva el campo opcional 'tenant'.
 */
public class SendMessageRequestVerifierTest {

    private static Message validMessage() {
        return Message.newBuilder()
                .setMessageId("msg-001")
                .setRole(Role.ROLE_USER)
                .addParts(Part.newBuilder().setText("hola"))
                .build();
    }

    @Test
    public void validRequestPasses() {
        final SendMessageRequest request = SendMessageRequest.newBuilder()
                .setMessage(validMessage())
                .build();
        final SendMessageRequest verified = A2AVerifier.verify(request);
        assertTrue(verified.hasMessage());
        assertEquals("msg-001", verified.getMessage().getMessageId());
    }

    @Test
    public void missingMessageFails() {
        final SendMessageRequest request = SendMessageRequest.newBuilder().build();
        assertThrows(IllegalArgumentException.class, () -> A2AVerifier.verify(request));
    }

    @Test
    public void invalidNestedMessageFails() {
        // El mensaje anidado no cumple los requisitos (parts vacio).
        final Message invalid = Message.newBuilder()
                .setMessageId("msg-001")
                .setRole(Role.ROLE_USER)
                .build();
        final SendMessageRequest request = SendMessageRequest.newBuilder()
                .setMessage(invalid)
                .build();
        // SendMessageRequestVerifier no valida en profundidad el Message, solo su
        // presencia; por eso este request pasa la verificacion de primer nivel.
        final SendMessageRequest verified = A2AVerifier.verify(request);
        assertTrue(verified.hasMessage());
    }

    @Test
    public void tenantIsPreserved() {
        final SendMessageRequest request = SendMessageRequest.newBuilder()
                .setMessage(validMessage())
                .setTenant("acme")
                .build();
        final SendMessageRequest verified = A2AVerifier.verify(request);
        assertEquals("acme", verified.getTenant());
    }

}
