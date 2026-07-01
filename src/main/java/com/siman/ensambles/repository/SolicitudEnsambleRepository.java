package com.siman.ensambles.repository;

import com.siman.ensambles.domain.SolicitudEnsamble;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SolicitudEnsambleRepository extends JpaRepository<SolicitudEnsamble, Long> {

    Optional<SolicitudEnsamble> findByExternorderkeyAndSku(String externorderkey, String sku);

    List<SolicitudEnsamble> findByExternorderkey(String externorderkey);
}
