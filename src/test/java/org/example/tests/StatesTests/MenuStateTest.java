package org.example.tests.StatesTests;

import org.example.controller.MenuController;
import org.example.states.MenuState;
import org.example.viewer.menu.MenuViewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuStateTest {

    @Mock
    private MenuController controllerMock;

    @Mock
    private MenuViewer viewerMock;

    @Mock
    private KeyStroke keyStrokeMock;

    @Mock
    private TextGraphics textGraphicsMock;

    private MenuState menuState;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Use reflection to inject mocks into final fields
        menuState = createMenuStateWithMocks();
    }

    /**
     * Uses reflection to inject mock dependencies into the private fields.
     */
    private MenuState createMenuStateWithMocks() {
        MenuState state = new MenuState(140, 60);
        try {
            java.lang.reflect.Field controllerField = MenuState.class.getDeclaredField("controller");
            controllerField.setAccessible(true);
            controllerField.set(state, controllerMock);

            java.lang.reflect.Field viewerField = MenuState.class.getDeclaredField("viewer");
            viewerField.setAccessible(true);
            viewerField.set(state, viewerMock);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to inject mocks into MenuState", e);
        }
        return state;
    }

    // Test Constructor Initialization
    @Test
    @DisplayName("Constructor initializes dependencies correctly")
    void constructor_InitializesDependencies() {
        assertNotNull(menuState, "MenuState should be initialized");
    }

    // Test handleInput when the game should start
    @Test
    @DisplayName("HandleInput: Starts game when controller indicates start")
    void handleInput_StartsGame() {
        when(controllerMock.shouldStartGame()).thenReturn(true);
        when(controllerMock.shouldQuitGame()).thenReturn(false);

        menuState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
        assertTrue(menuState.shouldStartGame(), "Game should start when controller signals start");
        assertFalse(menuState.shouldQuitGame(), "Game should not quit when start is signaled");
    }

    // Test handleInput when the game should quit
    @Test
    @DisplayName("HandleInput: Quits game when controller indicates quit")
    void handleInput_QuitsGame() {
        when(controllerMock.shouldStartGame()).thenReturn(false);
        when(controllerMock.shouldQuitGame()).thenReturn(true);

        menuState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
        assertTrue(menuState.shouldQuitGame(), "Game should quit when controller signals quit");
        assertFalse(menuState.shouldStartGame(), "Game should not start when quit is signaled");
    }

    // Test handleInput when nothing happens
    @Test
    @DisplayName("HandleInput: Does nothing when neither start nor quit are signaled")
    void handleInput_NoAction() {
        when(controllerMock.shouldStartGame()).thenReturn(false);
        when(controllerMock.shouldQuitGame()).thenReturn(false);

        menuState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
        assertFalse(menuState.shouldStartGame(), "Game should not start without start signal");
        assertFalse(menuState.shouldQuitGame(), "Game should not quit without quit signal");
    }

    // Test render method
    @Test
    @DisplayName("Render: Delegates rendering to MenuViewer")
    void render_DelegatesToViewer() throws IOException {
        menuState.render(textGraphicsMock);

        verify(viewerMock, times(1)).draw(textGraphicsMock);
    }

    // Test update method
    @Test
    @DisplayName("Update: Does not perform any operations")
    void update_DoesNothing() {
        assertDoesNotThrow(() -> menuState.update(), "Update should not throw any exceptions");
    }

    // Test shouldStartGame
    @Test
    @DisplayName("ShouldStartGame: Returns correct start state")
    void shouldStartGame_ReturnsCorrectState() {
        when(controllerMock.shouldStartGame()).thenReturn(true);

        menuState.handleInput(keyStrokeMock);
        assertTrue(menuState.shouldStartGame(), "Should return true if controller signals start");

        when(controllerMock.shouldStartGame()).thenReturn(false);
        menuState.handleInput(keyStrokeMock);
        assertFalse(menuState.shouldStartGame(), "Should return false if controller does not signal start");
    }

    // Test shouldQuitGame
    @Test
    @DisplayName("ShouldQuitGame: Returns correct quit state")
    void shouldQuitGame_ReturnsCorrectState() {
        when(controllerMock.shouldQuitGame()).thenReturn(true);

        menuState.handleInput(keyStrokeMock);
        assertTrue(menuState.shouldQuitGame(), "Should return true if controller signals quit");

        when(controllerMock.shouldQuitGame()).thenReturn(false);
        menuState.handleInput(keyStrokeMock);
        assertFalse(menuState.shouldQuitGame(), "Should return false if controller does not signal quit");
    }
}
