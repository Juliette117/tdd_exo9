package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FrameTest {

    @Test
    void shouldIncreaseScoreWhenFirstRollIsMadeInStandardFrame() {
        IGenerateur generateur = mock(IGenerateur.class);
        when(generateur.randomPin(10))
                .thenReturn(4);
        Frame frame = new Frame(generateur, false);
        boolean accepted = frame.makeRoll();
        assertTrue(accepted);
        assertEquals(4, frame.getScore());
        
    }
}
