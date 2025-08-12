package org.example;

abstract class Tree {
    private static final double GENERAL_TREE_GROW_FACTOR = 0.2;

    protected String name;
    protected double trunkDiameter;
    protected int branchCount;
    protected long leavesCount;
    protected LeafType leafType;

    protected Tree(String name, double trunkDiameter, int branchCount, long leavesCount) {
        this.name = name;
        this.trunkDiameter = trunkDiameter;
        this.branchCount = branchCount;
        this.leavesCount = leavesCount;
    }

    void grow() {
        this.trunkDiameter += this.trunkDiameter * GENERAL_TREE_GROW_FACTOR;
        this.branchCount += (int) (this.branchCount * GENERAL_TREE_GROW_FACTOR); // by design precision loss risk
        this.leavesCount += (long) (this.leavesCount * GENERAL_TREE_GROW_FACTOR); // by design precision loss risk
    }

    String getName() {
        return name;
    }

    LeafType getLeafType() {
        return leafType;
    }

    double getTrunkDiameter() {
        return trunkDiameter;
    }

    int getBranchCount() {
        return branchCount;
    }

    long getLeavesCount() {
        return leavesCount;
    }
}
