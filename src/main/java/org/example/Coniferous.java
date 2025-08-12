package org.example;

class Coniferous extends Tree {
    private static final double NEEDLE_GROW_FACTOR = 0.5;

    Coniferous(String name, double trunkDiameter, int branchCount, long leavesCount) {
        super(name, trunkDiameter, branchCount, leavesCount);
        super.leafType = LeafType.NEEDLES;
    }

    @Override
    void grow() {
        super.grow();
        this.leavesCount += (long) (this.leavesCount * NEEDLE_GROW_FACTOR);
    }
}
