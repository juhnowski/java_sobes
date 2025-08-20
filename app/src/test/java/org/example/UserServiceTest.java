package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppTest {

    @Mock
    private UserRepository userRepository; 

    @InjectMocks
    private UserService userService;

    @Test 
    void testGetUserNameById_WhenUserExists() {
    	Long userId = 1L;
	    String expectedName = "Alice";
	    User mockUser = new User(userId, expectedName);

	when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));
    	Optional<String> result = userService.getUserNameById(userId);
   
	    assertTrue(result.isPresent(), "Результат должен быть present");
	    assertEquals(expectedName, result.get(), "Имя пользователя должно быть Alice");
    
    	// Проверяем, что метод был вызван один раз с нужным аргументом
        verify(userRepository, times(1)).findById(userId);
    }

    @Test
    public void testGetUserNameById_WhenUserNotExists() {
        // Arrange
        Long userId = 999L;

        // Mock: верни пустой Optional
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act
        Optional<String> result = userService.getUserNameById(userId);

        // Assert
        assertFalse(result.isPresent(), "Результат должен быть empty, если пользователь не найден");

        // Проверяем вызов
        verify(userRepository, times(1)).findById(userId);
    }


}
