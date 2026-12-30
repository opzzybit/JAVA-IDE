package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.Neighbor;
import java.util.List;

public interface NeighborRepository {
    public Neighbor save(Neighbor neighbor);

    public List<Neighbor> saveAll(List<Neighbor> neighborList);

    public Neighbor findById(int neighborIdentifier);

    public Neighbor findByEmail(String emailAddress);

    public boolean existsById(int neighborIdentifier);

    public List<Neighbor> findAll();

    public List<Neighbor> findAllById(List<Integer> neighborIdentifiers);

    public long count();

    public void deleteById(int neighborIdentifier);

    public void delete(Neighbor neighbor);

    public void deleteAllById(List<Integer> neighborIdentifiers);

    public void deleteAll(List<Neighbor> neighborList);

    public void deleteAll();
}
