import React, { useEffect, useState } from 'react';.

import MenuItem from 'app/shared/layout/menus/menu-item';
import { useAppSelector } from 'app/config/store';
import { PARKIOX_ACTIVE_ROLE_KEY, PARKIOX_ROLE_CHANGE_EVENT } from 'app/shared/layout/header/header';

const EntitiesMenuItems = () => {
  const authorities: string[] = useAppSelector(state => state.authentication?.account?.authorities ?? []);
  const isAdmin = authorities.includes('ROLE_ADMIN');
  const hasArrendador = authorities.includes('ROLE_ARRENDADOR');
  const hasArrendatario = authorities.includes('ROLE_ARRENDATARIO');

  const [activeRole, setActiveRole] = useState<string | null>(() => localStorage.getItem(PARKIOX_ACTIVE_ROLE_KEY));

  useEffect(() => {
    const onRoleChange = (event: Event) => {
      const customEvent = event as CustomEvent<string>;
      setActiveRole(customEvent.detail);
    };
    globalThis.addEventListener(PARKIOX_ROLE_CHANGE_EVENT, onRoleChange);
    return () => globalThis.removeEventListener(PARKIOX_ROLE_CHANGE_EVENT, onRoleChange);
  }, []);

  const effectiveRole =
    hasArrendador && hasArrendatario
      ? activeRole || 'ROLE_ARRENDADOR'
      : hasArrendador
        ? 'ROLE_ARRENDADOR'
        : hasArrendatario
          ? 'ROLE_ARRENDATARIO'
          : null;

  const canManageSitios = isAdmin || effectiveRole === 'ROLE_ARRENDADOR';
  const canUseArrendatarioFlow = isAdmin || effectiveRole === 'ROLE_ARRENDATARIO';

  return (
    <>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}

      {isAdmin && (
        <>
          <MenuItem icon="id-card" to="/cuenta">
            Cuentas
          </MenuItem>
          <MenuItem icon="users" to="/usuario">
            Usuarios
          </MenuItem>
        </>
      )}

      {(canManageSitios || canUseArrendatarioFlow) && (
        <>
          <MenuItem icon="map-marker-alt" to="/sitio">
            Sitios
          </MenuItem>
          <MenuItem icon="list" to="/reserva">
            Reservas
          </MenuItem>
          <MenuItem icon="asterisk" to="/pago">
            Pagos
          </MenuItem>
          <MenuItem icon="book" to="/historial">
            Historial
          </MenuItem>
        </>
      )}

      {canManageSitios && (
        <>
          <MenuItem icon="eye" to="/foto-sitio">
            Fotos de Sitio
          </MenuItem>
          <MenuItem icon="th-list" to="/espacio">
            Espacios
          </MenuItem>
          <MenuItem icon="eye" to="/foto-espacio">
            Fotos de Espacio
          </MenuItem>
          <MenuItem icon="tag" to="/tarifa">
            Tarifas
          </MenuItem>
          <MenuItem icon="th-list" to="/horario-tarifa">
            Horarios de Tarifa
          </MenuItem>
          <MenuItem icon="sign-in-alt" to="/registro-entrada-salida">
            Entradas y Salidas
          </MenuItem>
        </>
      )}

      {canUseArrendatarioFlow && (
        <>
          <MenuItem icon="heart" to="/favorito">
            Favoritos
          </MenuItem>
          <MenuItem icon="road" to="/vehiculo">
            Vehículos
          </MenuItem>
          <MenuItem icon="id-card" to="/cuenta-vehiculo">
            Cuentas Vehículo
          </MenuItem>
          <MenuItem icon="book" to="/resena">
            Reseñas
          </MenuItem>
        </>
      )}
    </>
  );
};

export default EntitiesMenuItems;