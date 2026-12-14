package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Sitio;
import co.edu.sena.parkiox.repository.SitioRepository;
import co.edu.sena.parkiox.security.AuthoritiesConstants;
import co.edu.sena.parkiox.security.SecurityUtils;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SitioService {

    private static final Logger LOG = LoggerFactory.getLogger(SitioService.class);

    private final SitioRepository sitioRepository;

    public SitioService(SitioRepository sitioRepository) {
        this.sitioRepository = sitioRepository;
    }

    public Sitio save(Sitio sitio) {
        LOG.debug("Request to save Sitio : {}", sitio);
        return sitioRepository.save(sitio);
    }

    public Sitio update(Sitio sitio) {
        LOG.debug("Request to update Sitio : {}", sitio);
        return sitioRepository.save(sitio);
    }

    public Optional<Sitio> partialUpdate(Sitio sitio) {
        LOG.debug("Request to partially update Sitio : {}", sitio);

        return sitioRepository
            .findById(sitio.getId())
            .map(existingSitio -> {
                updateIfPresent(existingSitio::setNombre, sitio.getNombre());
                updateIfPresent(existingSitio::setDireccion, sitio.getDireccion());
                updateIfPresent(existingSitio::setTelefono, sitio.getTelefono());
                updateIfPresent(existingSitio::setHorarioApertura, sitio.getHorarioApertura());
                updateIfPresent(existingSitio::setHorarioCierre, sitio.getHorarioCierre());
                updateIfPresent(existingSitio::setDescripcion, sitio.getDescripcion());
                updateIfPresent(existingSitio::setUrlCertificadoCtl, sitio.getUrlCertificadoCtl());

                return existingSitio;
            })
            .map(sitioRepository::save);
    }

    @Transactional(readOnly = true)
    public Page<Sitio> findAll(Pageable pageable) {
        LOG.debug("Request to get Sitios according to current user role");
        String currentLogin = SecurityUtils.getCurrentUserLogin().orElse("");
        boolean isAdmin = SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ADMIN);
        boolean isArrendador = SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ARRENDADOR);
        boolean isArrendatario = SecurityUtils.hasCurrentUserAnyOfAuthorities(AuthoritiesConstants.ARRENDATARIO);

        if (isAdmin || isArrendatario) {
            return sitioRepository.findAll(pageable);
        }

        if (isArrendador) {
            List<Sitio> todos = sitioRepository.findAll();
            return new PageImpl<>(todos, pageable, todos.size());
        }

        throw new AccessDeniedException("No tiene permisos para consultar sitios");
    }

    @Transactional(readOnly = true)
    public Optional<Sitio> findOne(Long id) {
        LOG.debug("Request to get Sitio : {}", id);
        return sitioRepository.findById(id);
    }

    public void delete(Long id) {
        LOG.debug("Request to delete Sitio : {}", id);
        sitioRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
