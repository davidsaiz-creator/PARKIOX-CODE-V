package co.edu.sena.parkiox.service;

import co.edu.sena.parkiox.domain.Authority;
import co.edu.sena.parkiox.domain.User;
import co.edu.sena.parkiox.domain.Usuario;
import co.edu.sena.parkiox.domain.enumeration.Rol;
import co.edu.sena.parkiox.repository.AuthorityRepository;
import co.edu.sena.parkiox.repository.UserRepository;
import co.edu.sena.parkiox.repository.UsuarioRepository;
import co.edu.sena.parkiox.security.AuthoritiesConstants;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.parkiox.domain.Usuario}.
 */
@Service
@Transactional
public class UsuarioService {

    private static final Logger LOG = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;

    private final UserRepository userRepository;

    private final AuthorityRepository authorityRepository;

    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
        UsuarioRepository usuarioRepository,
        UserRepository userRepository,
        AuthorityRepository authorityRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.userRepository = userRepository;
        this.authorityRepository = authorityRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Save a usuario.
     *
     * @param usuario the entity to save.
     * @return the persisted entity.
     */
    public Usuario save(Usuario usuario) {
        LOG.debug("Request to save Usuario : {}", usuario);
        if (usuario.getRol() == null) {
            usuario.setRol(Rol.ARRENDATARIO);
        }
        encriptarPasswordSiAplica(usuario, null);
        Usuario saved = usuarioRepository.save(usuario);
        sincronizarAutoridadesUser(saved, false);
        return saved;
    }

    /**
     * Update a usuario.
     *
     * @param usuario the entity to save.
     * @return the persisted entity.
     */
    public Usuario update(Usuario usuario) {
        LOG.debug("Request to update Usuario : {}", usuario);
        if (usuario.getRol() == null) {
            usuario.setRol(Rol.ARRENDATARIO);
        }
        Usuario existente = usuario.getId() != null ? usuarioRepository.findById(usuario.getId()).orElse(null) : null;
        encriptarPasswordSiAplica(usuario, existente);
        Usuario saved = usuarioRepository.save(usuario);
        sincronizarAutoridadesUser(saved, true);
        return saved;
    }

    /**
     * Partially update a usuario.
     *
     * @param usuario the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<Usuario> partialUpdate(Usuario usuario) {
        LOG.debug("Request to partially update Usuario : {}", usuario);

        return usuarioRepository
            .findById(usuario.getId())
            .map(existingUsuario -> {
                if (usuario.getEmail() != null) {
                    existingUsuario.setEmail(usuario.getEmail());
                }
                if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
                    encriptarPasswordSiAplica(usuario, existingUsuario);
                    existingUsuario.setPassword(usuario.getPassword());
                }
                if (usuario.getRol() != null) {
                    existingUsuario.setRol(usuario.getRol());
                }
                if (usuario.getFechaCreacion() != null) {
                    existingUsuario.setFechaCreacion(usuario.getFechaCreacion());
                }
                return existingUsuario;
            })
            .map(usuarioRepository::save)
            .map(saved -> {
                sincronizarAutoridadesUser(saved, true);
                return saved;
            });
    }

    /**
     * Get all the usuarios.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        LOG.debug("Request to get all Usuarios");
        return usuarioRepository.findAll();
    }

    /**
     * Get all the usuarios where Cuenta is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    @Transactional(readOnly = true)
    public List<Usuario> findAllWhereCuentaIsNull() {
        LOG.debug("Request to get all usuarios where Cuenta is null");
        return StreamSupport.stream(usuarioRepository.findAll().spliterator(), false)
            .filter(usuario -> usuario.getCuenta() == null)
            .toList();
    }

    /**
     * Get one usuario by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<Usuario> findOne(Long id) {
        LOG.debug("Request to get Usuario : {}", id);
        return usuarioRepository.findById(id);
    }

    /**
     * Delete the usuario by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Usuario : {}", id);
        usuarioRepository.deleteById(id);
    }

    private void encriptarPasswordSiAplica(Usuario usuario, Usuario existente) {
        String rawOrHashed = usuario.getPassword();
        if (rawOrHashed == null || rawOrHashed.isBlank()) {
            if (existente != null) {
                usuario.setPassword(existente.getPassword());
            }
            return;
        }
        if (existente != null && rawOrHashed.equals(existente.getPassword())) {
            return;
        }
        if (!rawOrHashed.startsWith("$2a$") && !rawOrHashed.startsWith("$2b$") && !rawOrHashed.startsWith("$2y$")) {
            usuario.setPassword(passwordEncoder.encode(rawOrHashed));
        }
    }

    /**
     * Agrega la autoridad del rol actual al User de autenticacion conservando
     * autoridades previas (como ARRENDADOR + ARRENDATARIO) para permitir multi-rol.
     */
    private void sincronizarAutoridadesUser(Usuario usuario, boolean esActualizacion) {
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            return;
        }
        userRepository
            .findOneByEmailIgnoreCase(usuario.getEmail())
            .ifPresent(authUser -> {
                Set<Authority> authorities = new HashSet<>(authUser.getAuthorities());
                String autoridadNueva = usuario.getRol() == Rol.ARRENDADOR
                    ? AuthoritiesConstants.ARRENDADOR
                    : AuthoritiesConstants.ARRENDATARIO;

                authorityRepository.findById(autoridadNueva).ifPresent(authorities::add);
                if (!esActualizacion) {
                    authorityRepository.findById(AuthoritiesConstants.USER).ifPresent(authorities::add);
                }
                authUser.setAuthorities(authorities);
                userRepository.save(authUser);
            });
    }
}
