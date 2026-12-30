package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.Neighbor;
import com.friendlyNeighbours.exceptions.*;
import java.util.ArrayList;
import java.util.List;

public class NeighborRepositoryImplementation implements NeighborRepository {
    private List<Neighbor> storedNeighbors = new ArrayList<>();

    @Override
    public Neighbor save(Neighbor neighbor) {
        if (neighbor == null) {
            throw new InvalidInputException("Neighbor cannot be null");
        }
        if (existsById(neighbor.getNeighborId())) {
            Neighbor existingNeighbor = findById(neighbor.getNeighborId());
            int existingIndex = storedNeighbors.indexOf(existingNeighbor);
            storedNeighbors.set(existingIndex, neighbor);
        } else {
            storedNeighbors.add(neighbor);
        }
        return neighbor;
    }

    @Override
    public List<Neighbor> saveAll(List<Neighbor> neighborList) {
        if (neighborList == null) {
            throw new InvalidInputException("Neighbor list cannot be null");
        }
        List<Neighbor> savedNeighbors = new ArrayList<>();
        for (Neighbor neighbor : neighborList) {
            savedNeighbors.add(save(neighbor));
        }
        return savedNeighbors;
    }

    @Override
    public Neighbor findById(int neighborIdentifier) {
        for (Neighbor neighbor : storedNeighbors) {
            if (neighbor.getNeighborId() == neighborIdentifier) {
                return neighbor;
            }
        }
        throw new ResourceNotFoundException("Neighbor not found");
    }

    @Override
    public Neighbor findByEmail(String emailAddress) {
        if (emailAddress == null) {
            throw new InvalidInputException("Email address cannot be null");
        }
        for (Neighbor neighbor : storedNeighbors) {
            if (neighbor.getEmail().equalsIgnoreCase(emailAddress)) {
                return neighbor;
            }
        }
        throw new ResourceNotFoundException("Neighbor not found");
    }

    @Override
    public boolean existsById(int neighborIdentifier) {
        for (Neighbor neighbor : storedNeighbors) {
            if (neighbor.getNeighborId() == neighborIdentifier) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Neighbor> findAll() {
        return new ArrayList<>(storedNeighbors);
    }

    @Override
    public List<Neighbor> findAllById(List<Integer> neighborIdentifiers) {
        if (neighborIdentifiers == null || neighborIdentifiers.contains(null)) {
            throw new InvalidInputException("Neighbor identifiers cannot be null");
        }
        List<Neighbor> matchingNeighbors = new ArrayList<>();
        for (int neighborIdentifier : neighborIdentifiers) {
            if (existsById(neighborIdentifier)) {
                matchingNeighbors.add(findById(neighborIdentifier));
            }
        }
        return matchingNeighbors;
    }

    @Override
    public long count() {
        return storedNeighbors.size();
    }

    @Override
    public void deleteById(int neighborIdentifier) {
        Neighbor foundNeighbor = findById(neighborIdentifier);
        storedNeighbors.remove(foundNeighbor);
    }

    @Override
    public void delete(Neighbor neighbor) {
        if (neighbor == null) {
            throw new InvalidInputException("Neighbor cannot be null");
        }
        if (!storedNeighbors.contains(neighbor)) {
            throw new ResourceNotFoundException("Neighbor not found");
        }
        storedNeighbors.remove(neighbor);
    }

    @Override
    public void deleteAllById(List<Integer> neighborIdentifiers) {
        if (neighborIdentifiers == null || neighborIdentifiers.contains(null)) {
            throw new InvalidInputException("Neighbor identifiers cannot be null");
        }
        for (int neighborIdentifier : neighborIdentifiers) {
            deleteById(neighborIdentifier);
        }
    }

    @Override
    public void deleteAll(List<Neighbor> neighborList) {
        if (neighborList == null) {
            throw new InvalidInputException("Neighbor list cannot be null");
        }
        for (Neighbor neighbor : neighborList) {
            delete(neighbor);
        }
    }

    @Override
    public void deleteAll() {
        storedNeighbors.clear();
    }
}
