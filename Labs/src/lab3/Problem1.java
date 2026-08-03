package lab3;

// Problem 1: The Game of 2048

import tester.Tester;

interface IGamePiece {
    int getValue();
    IGamePiece merge(IGamePiece other);
    boolean isValid();
};

class BaseTile implements IGamePiece {
    int value;

    BaseTile(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public IGamePiece merge(IGamePiece other) {
        return new MergeTile(this, other);
    }

    public boolean isValid() {
        return true;
    }
}

class MergeTile implements IGamePiece {
    IGamePiece tile1, tile2;

    MergeTile(IGamePiece tile1, IGamePiece tile2) {
        this.tile1 = tile1;
        this.tile2 = tile2;
    }

    public int getValue() {
        return this.tile1.getValue() + this.tile2.getValue();
    }

    public IGamePiece merge(IGamePiece other) {
        return new MergeTile(this, other);
    }

    public boolean isValid() {
        return this.tile1.getValue() == this.tile2.getValue();
    }
}

class ExamplesGamePiece {
    ExamplesGamePiece() {};

    IGamePiece baseTile1 = new BaseTile(2);
    IGamePiece baseTile2 = new BaseTile(2);

    IGamePiece mergeTile = new MergeTile(baseTile1, baseTile2);

    // invalid merge-tile
    IGamePiece mergeTile2 = new MergeTile(mergeTile, baseTile1);


    boolean testGetValueMethod(Tester t) {
        return t.checkExpect(baseTile1.getValue(), 2) &&
                t.checkExpect(mergeTile.getValue(), 4);
    }

    IGamePiece expectedMergedTiles = new MergeTile(baseTile1, baseTile2);
    IGamePiece expectedMergedTiles2 = new MergeTile(mergeTile, mergeTile);
    boolean testMergeMethod(Tester t) {
        return t.checkExpect(baseTile1.merge(baseTile2), expectedMergedTiles) &&
                t.checkExpect(mergeTile.merge(mergeTile), expectedMergedTiles2);
    }

    boolean testIsValid(Tester t) {
        return t.checkExpect(baseTile1.isValid(), true) &&
                t.checkExpect(mergeTile.isValid(), true) &&
                t.checkExpect(mergeTile2.isValid(), false);
    }
}