package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * This class is responsible for creating a star-shaped board.
 * The board is filled with fields in the correct positions and initialized
 * with the appropriate state, whether it is a home field or a playable field.
 */
public class BoardImpl implements Board {
  private final int baseSize;
  private final Set<Field> allFields;
  private final int numPlayers;
  private final Set<Field> homeFields;

  /**
   * Initialize the parameter's use in the class.
   *
   * @param baseSize   this integer represent the size of a side of the hexagon inside the star.
   * @param numPlayers number of players in the game (should be 3 or 6).
   */
  public BoardImpl(int baseSize, int numPlayers) {
    this.baseSize = baseSize;
    this.numPlayers = numPlayers;
    this.homeFields = new HashSet<>();
    this.allFields = initializeBoard();
  }

  /**
   * Creates all the necessary fields to form the star-shaped board.
   * and determines whether each field is a home or a playable field.
   *
   * @return A list of all field positions.
   */
  private Set<Field> initializeBoard() {
    Set<Field> fields = new HashSet<>();
    int parity = (baseSize % 2 == 0) ? 0 : 1;
    int width = 4 * baseSize + 1;
    int height = 6 * baseSize + 1;
    int center = height / 2;
    boolean isValidA;
    boolean isValidB;
    boolean isPlayableA;
    boolean isPlayableB;
    for (int y = 0; y <= center; y++) {
      int indexUp = center - y;
      int indexDown = center + y;
      int offset = (y % 2 != 0) ? 1 : 0;
      isValidA = true;
      isValidB = (y % 2 == parity);
      for (int x = offset; x < width; x++) {
        isPlayableA = false;
        isPlayableB = false;
        Field fieldUp = new Field(x, indexUp);
        Field fieldDown = new Field(x, indexDown);
        if (x >= y && x < baseSize * 3 + 1) {
          if (isValidA) {
            if (!fields.contains(fieldUp)) {
              fields.add(fieldUp);
            }
            if (!fields.contains(fieldDown)) {
              fields.add(fieldDown);
            }
            isPlayableA = true;
          }
          isValidA = !isValidA;
        }
        if (x >= baseSize && x < width - y) {
          if (isValidB) {
            if (!fields.contains(fieldUp)) {
              fields.add(fieldUp);
            }
            if (!fields.contains(fieldDown)) {
              fields.add(fieldDown);
            }
            isPlayableB = true;
          }
          isValidB = !isValidB;
        }
        if (!(isPlayableA && isPlayableB)) {
          if (fields.contains(fieldUp)) {
            homeFields.add(fieldUp);
          }
          if (fields.contains(fieldDown)) {
            homeFields.add(fieldDown);
          }
        }
      }
    }
    List<Field> sortedFields = new ArrayList<>(fields);
    sortedFields.sort((f1, f2) -> {
      if (f1.y() != f2.y()) {
        return Integer.compare(f1.y(), f2.y());
      }
      return Integer.compare(f1.x(), f2.x());
    });
    return new LinkedHashSet<>(sortedFields);
  }

  @Override
  public Set<Field> getAllFields() {
    return Collections.unmodifiableSet(allFields);
  }

  @Override
  public Set<Field> getHomeFieldsForPlayer(int player) {
    Set<Field> playerHomeFields = new HashSet<>();
    int width = 4 * baseSize + 1;
    int height = 6 * baseSize + 1;
    int centerX = (width - 1) / 2;
    int centerY = (height - 1) / 2;
    for (Field f : homeFields) {
      if ((player == 3 && f.y() < centerY - baseSize && f.x() < centerX) // Top Left
          || (player == 1 && f.y() < centerY - baseSize && f.x() > centerX)  // Top right
          || (player == 5 && f.y() > centerY + baseSize && f.x() < centerX)  // Bottom left
          || (player == 2 && f.y() > centerY + baseSize && f.x() > centerX)  // Bottom right
          || (player == 0 && f.x() < centerX - baseSize)                     // left
          || (player == 4 && f.x() > centerX + baseSize)) {                     // right
        playerHomeFields.add(f);
      }
    }
    return playerHomeFields;
  }

  @Override
  public Set<Field> getAllHomeFields() {
    return Collections.unmodifiableSet(homeFields);
  }

  @Override
  public Set<Field> getTargetFieldsForPlayer(int player) {
    // Goals are located on the opposite side of the starting point.
    return getHomeFieldsForPlayer((player + numPlayers / 2) % numPlayers);
  }
  //********************************** TP2 *********************************//

  @Override
  public Set<Field> getNeighbours(Field field) {
    Set<Field> neighbours = new HashSet<>();
    if (!allFields.contains(field)) {
      throw new FieldException("Origin Field is not valid");
    }
    for (Field f : allFields) {
      if (f.x() >= field.x() - 1 && f.x() <= field.x() + 1
          && f.y() >= field.y() - 2 && f.y() <= field.y() + 2
          && !f.equals(field)) {
        neighbours.add(f);
      }
    }
    return neighbours;
  }

  @Override
  public Field getExtendedNeighbour(Field field, Field field1) {
    Field extendedNeighbour = null;
    Set<Field> neighbours = getNeighbours(field);
    if (!neighbours.contains(field1)) {
      throw new FieldException("Neighbour " + field1 + " is not a neighbours");
    } else {
      int x = 2 * field1.x() - field.x();
      int y = 2 * field1.y() - field.y();
      extendedNeighbour = new Field(x, y);
      if (!allFields.contains(extendedNeighbour)) {
        extendedNeighbour = null;
      }
    }
    //return allFields.contains(extendedNeighbour) ? extendedNeighbour : null;
    return extendedNeighbour;
  }
}
