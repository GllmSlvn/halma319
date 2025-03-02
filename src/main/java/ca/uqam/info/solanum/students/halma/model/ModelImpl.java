package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * This class manage the game state, including player information, the game board and player field.
 */
public class ModelImpl implements Model, ModelReadOnly {
  private final String[] playersName;
  private int currentPlayer;
  private final Board board;
  private final List<List<Field>> playerFields;
  private final int numPlayers;
  private final int baseSize;

  /**
   * Initialize the parameters to construct a new game model including the board, the player fields
   * and sets the starting player.
   *
   * @param baseSize this integer represent the size of a side of the hexagon inside the star.
   * @param players  Is a list of all the name of the players.
   */
  public ModelImpl(int baseSize, String[] players) {
    this.playersName = players;
    this.numPlayers = players.length;
    this.baseSize = baseSize;
    this.currentPlayer = 0;
    this.board = new BoardImpl(baseSize, numPlayers);
    this.playerFields = initializePlayersField();
  }

  /**
   * Create a list of starting field per player.
   *
   * @return field A list (of list) of all homeField per player.
   */
  private List<List<Field>> initializePlayersField() {
    List<List<Field>> field = new ArrayList<>();
    for (int i = 0; i < playersName.length; i++) {
      field.add(new ArrayList<>(board.getHomeFieldsForPlayer(i)) {
      });
    }
    return field;
  }

  @Override
  public String[] getPlayerNames() {
    return playersName.clone();
  }

  @Override
  public Set<Field> getPlayerFields(int playerIndex) {
    return Set.copyOf(playerFields.get(playerIndex));
  }

  @Override
  public int getCurrentPlayer() {
    return currentPlayer;
  }

  @Override
  public Board getBoard() {
    return board;
  }

  @Override
  public boolean isClear(Field field) throws FieldException {
    if (!board.getAllFields().contains(field)) {
      throw new FieldException("Case invalid");
    }
    for (List<Field> champs : playerFields) {
      if (champs.contains(field)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public void occupyField(int i, Field field) throws FieldException {
    if (i < 0 || i >= numPlayers) {
      throw new FieldException("Invalid player index");
    }
    if (!board.getAllFields().contains(field)) {
      throw new FieldException("Invalid field");
    }
    if (!isClear(field)) {
      throw new FieldException("Field is already occupied");
    }
    playerFields.get(i).add(field);
  }

  @Override
  public void clearField(Field field) throws ModelAccessConsistencyException {
    boolean fieldCleared = false;
    for (List<Field> playerField : playerFields) {
      if (playerField.remove(field)) {
        fieldCleared = true;
        break;
      }
    }
    if (!fieldCleared) {
      throw new ModelAccessConsistencyException("Field is not currently occupied");
    }
  }

  @Override
  public void setCurrentPlayer(int playerIndex) {
    if (playerIndex < 0 || playerIndex >= numPlayers) {
      throw new ModelAccessConsistencyException("Invalid player index");
    }
    this.currentPlayer = playerIndex;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == null) {
      return false;
    }
    if (this == obj || getClass() != obj.getClass()) {
      return true;
    }
    ModelImpl model = (ModelImpl) obj;
    return baseSize == model.baseSize
        && numPlayers == model.numPlayers
        && currentPlayer == model.currentPlayer
        && Arrays.equals(playersName, model.playersName)
        && Objects.equals(board, model.board)
        && Objects.equals(playerFields, model.playerFields);
  }

  @Override
  public int hashCode() {
    int result = Objects.hash(baseSize);
    result = 31 * result + Arrays.hashCode(playersName);
    return result;
  }
}
