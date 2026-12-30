package com.friendlyNeighbours.services;

import com.friendlyNeighbours.data.models.Neighbor;
import com.friendlyNeighbours.data.repositories.NeighborRepository;
import com.friendlyNeighbours.data.repositories.NeighborRepositoryImplementation;
import com.friendlyNeighbours.exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NeighborRepositoryTest {

    private NeighborRepository neighborRepository;
    private Neighbor firstNeighbor;
    private Neighbor secondNeighbor;
    private Neighbor thirdNeighbor;
    private Neighbor fourthNeighbor;
    private Neighbor fifthNeighbor;

    @BeforeEach
    public void setUp() {
        neighborRepository = new NeighborRepositoryImplementation();
        firstNeighbor = new Neighbor(101, "Opzzy", "opzzy@gmail.com", "2008");
        secondNeighbor = new Neighbor(102, "Opeyemi", "opeyemi@gmail.com", "1234");
        thirdNeighbor = new Neighbor(103, "Precious", "precious@gmail.com", "5678");
        fourthNeighbor = new Neighbor(104, "Isaac", "isaac@gmail.com", "4321");
        fifthNeighbor = new Neighbor(105, "Miracle", "miracle@gmail.com", "8765");
    }

    @Test
    public void testThatNeighborRepository_Exists() {
        assertNotNull(neighborRepository);
    }

    @Test
    public void testThatRepository_StartsEmpty() {
        assertEquals(0, neighborRepository.count());
        assertTrue(neighborRepository.findAll().isEmpty());
    }

    @Test
    public void testThatNeighborCanBeSaved() {
        neighborRepository.save(firstNeighbor);

        assertEquals(1, neighborRepository.count());
        assertEquals(firstNeighbor, neighborRepository.findById(101));
    }

    @Test
    public void testThatFiveNeighborsCanBeSaved() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        assertEquals(5, neighborRepository.count());
    }

    @Test
    public void testThatSavingExistingNeighbor_UpdatesWithoutDuplicating() {
        neighborRepository.save(firstNeighbor);
        Neighbor updatedNeighbor = new Neighbor(101, "Opzzy Updated", "opzzy@gmail.com", "2008");

        neighborRepository.save(updatedNeighbor);

        assertEquals(1, neighborRepository.count());
        assertEquals("Opzzy Updated", neighborRepository.findById(101).getName());
    }

    @Test
    public void testThatSavingNullNeighbor_ThrowsException() {
        InvalidInputException error = assertThrows(InvalidInputException.class, () -> neighborRepository.save(null));
        System.err.println(error.getMessage());
        assertEquals("Neighbor cannot be null", error.getMessage());
    }

    @Test
    public void testThatNeighborCanBeFoundById() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        assertEquals("Isaac", neighborRepository.findById(104).getName());
    }

    @Test
    public void testThatFindByIdWithMissingId_ThrowsException() {
        ResourceNotFoundException error = assertThrows(ResourceNotFoundException.class, () -> neighborRepository.findById(999));
        System.err.println(error.getMessage());
        assertEquals("Neighbor not found", error.getMessage());
    }

    @Test
    public void testThatNeighborCanBeFoundByEmail() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(fifthNeighbor);

        assertEquals(105, neighborRepository.findByEmail("miracle@gmail.com").getNeighborId());
    }

    @Test
    public void testThatFindByEmailWithNullEmail_ThrowsException() {
        InvalidInputException error = assertThrows(InvalidInputException.class, () -> neighborRepository.findByEmail(null));
        System.err.println(error.getMessage());
        assertEquals("Email address cannot be null", error.getMessage());
    }

    @Test
    public void testThatFindByEmailWithMissingEmail_ThrowsException() {
        ResourceNotFoundException error = assertThrows(ResourceNotFoundException.class, () -> neighborRepository.findByEmail("Joseph@gmail.com"));
        System.err.println(error.getMessage());
        assertEquals("Neighbor not found", error.getMessage());
    }

    @Test
    public void testThatExistsById_ChecksIfNeighborIsPresent() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(thirdNeighbor);

        assertTrue(neighborRepository.existsById(103));
        assertFalse(neighborRepository.existsById(999));
    }

    @Test
    public void testThatFindAll_ReturnsAllFiveNeighbors() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        assertEquals(5, neighborRepository.findAll().size());
    }

    @Test
    public void testThatNeighborCanBeDeletedById() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        neighborRepository.deleteById(103);

        assertEquals(4, neighborRepository.count());
        assertFalse(neighborRepository.existsById(103));
    }

    @Test
    public void testThatDeleteByIdWithMissingId_ThrowsException() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.deleteById(101);

        ResourceNotFoundException error = assertThrows(ResourceNotFoundException.class, () -> neighborRepository.deleteById(101));
        System.err.println(error.getMessage());
        assertEquals("Neighbor not found", error.getMessage());
    }

    @Test
    public void testThatNeighborCanBeDeletedByEntity() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        neighborRepository.delete(fourthNeighbor);

        assertEquals(4, neighborRepository.count());
        assertFalse(neighborRepository.existsById(104));
    }

    @Test
    public void testThatDeleteWithNullNeighbor_ThrowsException() {
        InvalidInputException error = assertThrows(InvalidInputException.class, () -> neighborRepository.delete(null));
        System.err.println(error.getMessage());
        assertEquals("Neighbor cannot be null", error.getMessage());
    }

    @Test
    public void testThatDeleteWithUnstoredNeighbor_ThrowsException() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.delete(firstNeighbor);

        ResourceNotFoundException error = assertThrows(ResourceNotFoundException.class, () -> neighborRepository.delete(firstNeighbor));
        System.err.println(error.getMessage());
        assertEquals("Neighbor not found", error.getMessage());
    }

    @Test
    public void testThatDeleteAll_ClearsRepository() {
        neighborRepository.save(firstNeighbor);
        neighborRepository.save(secondNeighbor);
        neighborRepository.save(thirdNeighbor);
        neighborRepository.save(fourthNeighbor);
        neighborRepository.save(fifthNeighbor);

        neighborRepository.deleteAll();

        assertEquals(0, neighborRepository.count());
    }
}
