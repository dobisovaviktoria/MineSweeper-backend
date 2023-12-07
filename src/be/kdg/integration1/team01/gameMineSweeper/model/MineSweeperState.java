package be.kdg.integration1.team01.gameMineSweeper.model;

public enum MineSweeperState {
    WonGame,
    LostGame,
    RevealCell,
    RevealedCell,
    MineCell,
    FlaggedCell,
    RevealedNeighbours,
    ContinuePlaying,
    InvalidPosition
}
