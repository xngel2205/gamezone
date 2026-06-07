package services;

import entities.VideoGame;
import exceptions.ValidationException;
import exceptions.VideoGameAlreadyExistsException;
import exceptions.VideoGameNotFoundException;
import java.util.List;

public interface VideoGameService {
    void addVideoGame(VideoGame game) throws ValidationException, VideoGameAlreadyExistsException;
    void updateVideoGame(String title, VideoGame newGame) throws ValidationException, VideoGameNotFoundException;
    void deleteVideoGame(String title) throws VideoGameNotFoundException;
    List<VideoGame> getAllVideoGames();
    VideoGame getByTitle(String title);
    List<VideoGame> searchByTitle(String titleQuery);
    List<VideoGame> searchByPlatform(String platformQuery);
    List<VideoGame> filterGames(String titleQuery, String platformQuery);
    int getTotalStock();
}
