package org.esercizi.gamebacklog.services;

import org.esercizi.gamebacklog.dto.CreateGameRequest;
import org.esercizi.gamebacklog.exceptions.InvalidGameDataException;
import org.esercizi.gamebacklog.model.GameStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;

class GameServiceTest {

    @Test
    void addGame_shouldRejectBacklogWithRating() {
        // Given
        GameService gameService = new GameService();

        CreateGameRequest request = new CreateGameRequest(
                "Hollow Knight",
                "PC",
                GameStatus.BACKLOG,
                8,
                LocalDate.of(2017, 2, 24)
        );

        // When / Then
        assertThrows(
                InvalidGameDataException.class,
                () -> gameService.addGame(request)
        );
    }

    @Test
    void addGame_shouldRejectCompletedWithoutRating() {
        // Given
        GameService gameService = new GameService();

        CreateGameRequest request = new CreateGameRequest(
                "Hollow Knight",
                "PC",
                GameStatus.COMPLETED,
                null,
                LocalDate.of(2017, 2, 24)
        );

        // When / Then
        assertThrows(
                InvalidGameDataException.class,
                () -> gameService.addGame(request)
        );
    }
}
