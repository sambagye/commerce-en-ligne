package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Achats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AchatsRepository extends JpaRepository<Achats, Long> {
}
