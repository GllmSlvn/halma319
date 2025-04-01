package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelReadOnly;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * This class manages the game state, including player information,
 * the game board, and player fields.
 */
public class ModelImpl implements Model, ModelReadOnly {
  private final String[] playersName;
  private int currentPlayer;
  private final Board board;
  private final List<Set<Field>> playerFields;
  private final int numPlayers;
  private final int baseSize;

  /**
   * Initializes the game model including the board,
   * the player fields, and sets the starting player.
   *
   * @param baseSize La taille de la base du plateau.
   * @param players  Les noms des joueurs.
   */
  public ModelImpl(int baseSize, String[] players) {
    this.playersName = players.clone();
    this.numPlayers = players.length;
    this.baseSize = baseSize;
    this.currentPlayer = 0;
    this.board = new BoardImpl(baseSize, numPlayers);
    this.playerFields = initializePlayersField();
  }

  /**
   * Creates a list of starting fields per player.
   */
  private List<Set<Field>> initializePlayersField() {
    List<Set<Field>> fields = new ArrayList<>();
    for (int i = 0; i < numPlayers; i++) {
      fields.add(new HashSet<>(board.getHomeFieldsForPlayer(i)));
    }
    return fields;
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
    validateField(field);
    for (Set<Field> fields : playerFields) {
      if (fields.contains(field)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public void occupyField(int playerIndex, Field field) throws FieldException {
    validatePlayerIndex(playerIndex);
    validateField(field);
    checkFieldAvailability(field);
    playerFields.get(playerIndex).add(field);
  }

  @Override
  public void clearField(Field field) throws FieldException {
    if (!removeFieldFromPlayerFields(field)) {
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

  private void validateField(Field field) throws FieldException {
    if (!board.getAllFields().contains(field)) {
      throw new FieldException("Invalid field");
    }
  }

  private void validatePlayerIndex(int i) throws FieldException {
    if (i < 0 || i >= numPlayers) {
      throw new FieldException("Invalid player index");
    }
  }

  private void checkFieldAvailability(Field field) throws FieldException {
    if (!isClear(field)) {
      throw new ModelAccessConsistencyException("Field is already occupied");
    }
  }

  private boolean removeFieldFromPlayerFields(Field field) {
    for (Set<Field> playerField : playerFields) {
      if (playerField.remove(field)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }
    return equalsModel((ModelImpl) obj);
  }

  private boolean equalsModel(ModelImpl model) {
    return baseSize == model.baseSize
        && numPlayers == model.numPlayers
        && currentPlayer == model.currentPlayer
        && Arrays.equals(playersName, model.playersName)
        && Objects.equals(playerFields, model.playerFields);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        baseSize,
        numPlayers,
        currentPlayer,
        Arrays.hashCode(playersName),
        playerFields
    );
  }
}
