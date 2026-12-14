package com.konsel.genelab.bio;

import com.konsel.genelab.model.Orf;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class OrfServiceTest {
    @Test
    void reverseComplement_basic() {
        assertEquals("ACGT", OrfService.reverseComplement("ACGT")); // palindromic stays same
        assertEquals("ACGT", OrfService.reverseComplement("ACGT"));
        assertEquals("TACG", OrfService.reverseComplement("CGTA"));
    }

    @Test
    void findOrfs_forward() {
        // ATG TAA gives one ORF of length 6 (2 codons) in frame +1
        List<Orf> orfs = OrfService.findOrfs("ATGTAA", 6);
        assertTrue(orfs.stream().anyMatch(o -> o.getLenNt() == 6 && o.getFrame() == +1));
    }

    @Test
    void findOrfs_offsetFrame() {
        // ATG starts at index 2 -> frame +3, ATG AAA TAA = 9 nt
        List<Orf> orfs = OrfService.findOrfs("AAATGAAATAA", 6);
        assertTrue(orfs.stream().anyMatch(o -> o.getLenNt() == 9 && o.getFrame() == +3));
    }

    @Test
    void findOrfs_backToBack() {
        // Two adjacent ORFs in the same frame must both be found
        List<Orf> orfs = OrfService.findOrfs("ATGTAAATGTAA", 6);
        assertEquals(2, orfs.stream().filter(o -> o.getFrame() == +1).count());
    }

    @Test
    void findOrfs_minLenFilter() {
        List<Orf> orfs = OrfService.findOrfs("ATGAAATAA", 9); // 9 nt required, but len=9 passes
        assertTrue(orfs.stream().anyMatch(o -> o.getLenNt() == 9));
    }

    @Test
    void findOrfs_reverseStrandUsesForwardCoordinates() {
        // Reverse complement of "GGGGTTACATT" is "AATGTAACCCC": ATG TAA at rc [1, 7),
        // which is forward-strand [4, 10)
        String fwd = "GGGGTTACATT";
        List<Orf> orfs = OrfService.findOrfs(fwd, 6);
        Orf rev = orfs.stream().filter(o -> o.getFrame() < 0).findFirst().orElseThrow();
        assertEquals(4, rev.getStart());
        assertEquals(10, rev.getEnd());
        assertEquals("ATGTAA", OrfService.reverseComplement(fwd.substring(rev.getStart(), rev.getEnd())));
    }
}
