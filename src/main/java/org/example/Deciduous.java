package org.example;

class Deciduous extends Tree {

    Deciduous(String name, double trunkDiameter, int branchCount, long leavesCount) {
        super(name, trunkDiameter, branchCount, leavesCount);
        super.leafType = LeafType.LEAVES;
    }
}
