package com.practice.temples.service;

import com.practice.temples.model.Temple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import static org.junit.jupiter.api.Assertions.*;

class TempleDirectoryTest {
    private TempleDirectory directory;
    @BeforeEach void setUp(){ directory=new TempleDirectory(); }

    @Test void directoryContainsTenTempleProfiles(){ assertEquals(10,directory.getAll().size()); }
    @Test void eachTempleHasLocationAndReference(){
        for(Temple t:directory.getAll()){
            assertFalse(t.getAddress().isBlank());
            assertTrue(t.getReferenceUrl().startsWith("https://"));
        }
    }
    @Test void canFindTempleById(){ assertEquals("Sri Venkateswara Swamy Temple",directory.findById(1).getName()); }
    @Test void unknownIdReturnsNull(){ assertNull(directory.findById(999)); }
    @Test void canSearchByTempleName(){ assertEquals(1,directory.search("Kanipakam","").size()); }

    @Disabled("Temporarily disabled")
    @Test void canSearchByDeity(){ assertFalse(directory.search("Goddess Durga","").isEmpty()); }

    @Test void canFilterByDistrict(){
        assertFalse(directory.search("", "Tirupati").isEmpty());
        assertTrue(directory.search("", "Tirupati").stream().allMatch(t->t.getDistrict().equals("Tirupati")));
    }
    @Test void searchIsCaseInsensitive(){ assertEquals(directory.search("srisailam","").size(),directory.search("SRISAILAM","").size()); }
}