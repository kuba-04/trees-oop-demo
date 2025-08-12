package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TreeTest {

    @Test
    void should_grow_deciduous_tree() {
        // given
        final var name = "oak";
        final var initialTrunkDiameter = 50;
        final var initialBranchCount = 100;
        final var initialLeavesCount = 1000;
        final var deciduous = new Deciduous(name, initialTrunkDiameter, initialBranchCount, initialLeavesCount);

        // when
        deciduous.grow();

        // then
        assertEquals(deciduous.getName(), name);
        assertEquals(deciduous.getLeafType(), LeafType.LEAVES);
        assertTrue(deciduous.getTrunkDiameter() > initialTrunkDiameter);
        assertTrue(deciduous.getBranchCount() > initialBranchCount);
        assertTrue(deciduous.getLeavesCount() > initialLeavesCount);
    }

    @Test
    void should_grow_coniferous_tree() {
        // given
        final var name = "cedar";
        final var initialTrunkDiameter = 50;
        final var initialBranchCount = 100;
        final var initialLeavesCount = 1000;
        final var coniferous = new Coniferous(name, initialTrunkDiameter, initialBranchCount, initialLeavesCount);

        // when
        coniferous.grow();

        // then
        assertEquals(coniferous.getName(), name);
        assertEquals(coniferous.getLeafType(), LeafType.NEEDLES);
        assertTrue(coniferous.getTrunkDiameter() > initialTrunkDiameter);
        assertTrue(coniferous.getBranchCount() > initialBranchCount);
        assertTrue(coniferous.getLeavesCount() > initialLeavesCount);
    }

    @Test
    void coniferous_should_grow_leaves_faster_than_deciduous() {
        // given
        final var leavesCount = 1_000_000;
        final var cedar = new Coniferous("cedar", 50, 100, leavesCount);
        final var oak = new Deciduous("oak", 50, 100, leavesCount);

        // when
        cedar.grow();
        oak.grow();

        // then
        assertTrue(cedar.getLeavesCount() > oak.getLeavesCount());
    }
}