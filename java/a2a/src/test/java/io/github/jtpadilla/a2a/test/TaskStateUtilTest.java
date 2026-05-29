package io.github.jtpadilla.a2a.test;

import com.google.lf.a2a.v1.TaskState;
import io.github.jtpadilla.a2a.server.lib.model.TaskStateUtil;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Verifica que {@link TaskStateUtil#isTerminal(TaskState)} clasifica los estados
 * conforme a lo definido en proto/lf/a2a/v1/a2a.proto, donde COMPLETED, FAILED,
 * CANCELED y REJECTED estan documentados como "terminal state".
 */
public class TaskStateUtilTest {

    @Test
    public void completedIsTerminal() {
        // Regresion: el proto marca COMPLETED como estado terminal.
        assertTrue(TaskStateUtil.isTerminal(TaskState.TASK_STATE_COMPLETED));
    }

    @Test
    public void failedIsTerminal() {
        assertTrue(TaskStateUtil.isTerminal(TaskState.TASK_STATE_FAILED));
    }

    @Test
    public void canceledIsTerminal() {
        assertTrue(TaskStateUtil.isTerminal(TaskState.TASK_STATE_CANCELED));
    }

    @Test
    public void rejectedIsTerminal() {
        assertTrue(TaskStateUtil.isTerminal(TaskState.TASK_STATE_REJECTED));
    }

    @Test
    public void nonTerminalStates() {
        assertFalse(TaskStateUtil.isTerminal(TaskState.TASK_STATE_UNSPECIFIED));
        assertFalse(TaskStateUtil.isTerminal(TaskState.TASK_STATE_SUBMITTED));
        assertFalse(TaskStateUtil.isTerminal(TaskState.TASK_STATE_WORKING));
        assertFalse(TaskStateUtil.isTerminal(TaskState.TASK_STATE_INPUT_REQUIRED));
        assertFalse(TaskStateUtil.isTerminal(TaskState.TASK_STATE_AUTH_REQUIRED));
    }

    @Test
    public void unrecognizedIsNotTerminal() {
        assertFalse(TaskStateUtil.isTerminal(TaskState.UNRECOGNIZED));
    }

}
