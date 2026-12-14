import './header.scss';

import React, { useEffect, useRef, useState } from 'react';
import { Nav, Navbar, NavDropdown } from 'react-bootstrap';
import { Link } from 'react-router';
import LoadingBar, { LoadingBarRef } from 'react-top-loading-bar';

import { useAppSelector } from 'app/config/store';
import { AccountMenu, AdminMenu, EntitiesMenu } from '../menus';

import { Brand, Home } from './header-components';

export const PARKIOX_ACTIVE_ROLE_KEY = 'parkiox_active_role';
export const PARKIOX_ROLE_CHANGE_EVENT = 'parkiox-role-change';

export interface IHeaderProps {
  isAuthenticated: boolean;
  isAdmin: boolean;
  ribbonEnv: string;
  isInProduction: boolean;
  isOpenAPIEnabled: boolean;
}

const Header = (props: IHeaderProps) => {
  const loadingBarRef = useRef<LoadingBarRef>(null);
  const loadingCount = useAppSelector(state => state.loadingBar.count);
  const authorities: string[] = useAppSelector(state => state.authentication?.account?.authorities ?? []);

  const hasArrendador = authorities.includes('ROLE_ARRENDADOR');
  const hasArrendatario = authorities.includes('ROLE_ARRENDATARIO');
  const hasBothRoles = hasArrendador && hasArrendatario;

  const getInitialActiveRole = (): 'ROLE_ARRENDADOR' | 'ROLE_ARRENDATARIO' | null => {
    const saved = localStorage.getItem(PARKIOX_ACTIVE_ROLE_KEY);
    if (saved === 'ROLE_ARRENDADOR' && hasArrendador) {
      return 'ROLE_ARRENDADOR';
    }
    if (saved === 'ROLE_ARRENDATARIO' && hasArrendatario) {
      return 'ROLE_ARRENDATARIO';
    }
    if (hasArrendador) {
      return 'ROLE_ARRENDADOR';
    }
    if (hasArrendatario) {
      return 'ROLE_ARRENDATARIO';
    }
    return null;
  };

  const [activeRole, setActiveRole] = useState<'ROLE_ARRENDADOR' | 'ROLE_ARRENDATARIO' | null>(getInitialActiveRole);

  useEffect(() => {
    const nextRole = getInitialActiveRole();
    setActiveRole(nextRole);
    if (nextRole) {
      localStorage.setItem(PARKIOX_ACTIVE_ROLE_KEY, nextRole);
      globalThis.dispatchEvent(new CustomEvent(PARKIOX_ROLE_CHANGE_EVENT, { detail: nextRole }));
    }
  }, [hasArrendador, hasArrendatario]);

  const handleRoleSwitch = (role: 'ROLE_ARRENDADOR' | 'ROLE_ARRENDATARIO') => {
    setActiveRole(role);
    localStorage.setItem(PARKIOX_ACTIVE_ROLE_KEY, role);
    globalThis.dispatchEvent(new CustomEvent(PARKIOX_ROLE_CHANGE_EVENT, { detail: role }));
  };

  useEffect(() => {
    if (loadingCount > 0) {
      loadingBarRef.current?.continuousStart();
    } else {
      loadingBarRef.current?.complete();
    }
  }, [loadingCount]);

  const scrollToSection = (e: React.MouseEvent<HTMLElement>, sectionId: string) => {
    if (globalThis.location.pathname === '/') {
      e.preventDefault();
      document.getElementById(sectionId)?.scrollIntoView({ behavior: 'smooth' });
    }
  };

  const renderDevRibbon = () =>
    !props.isInProduction && (
      <div className="ribbon dev">
        <a href="">Development</a>
      </div>
    );

  const effectiveRole = props.isAdmin
    ? 'ROLE_ADMIN'
    : hasBothRoles
      ? activeRole || 'ROLE_ARRENDADOR'
      : hasArrendador
        ? 'ROLE_ARRENDADOR'
        : 'ROLE_ARRENDATARIO';

  /* jhipster-needle-add-element-to-menu - JHipster will add new menu items here */

  return (
    <div id="app-header">
      {renderDevRibbon()}
      <LoadingBar ref={loadingBarRef} className="loading-bar" color="#f5b718" />
      <Navbar data-cy="navbar" data-bs-theme="dark" expand="md" fixed="top" className="parkiox-navbar" collapseOnSelect>
        <Navbar.Toggle aria-controls="header-tabs" aria-label="Menu" />
        <Brand />
        <Navbar.Collapse id="header-tabs">
          {!props.isAuthenticated ? (
            <>
              <Nav className="mx-auto gap-2">
                <Nav.Link href="/#inicio" onClick={e => scrollToSection(e, 'inicio')}>
                  Inicio
                </Nav.Link>
                <Nav.Link href="/#explorar" onClick={e => scrollToSection(e, 'explorar')}>
                  Explorar
                </Nav.Link>
                <Nav.Link href="/#como-funciona" onClick={e => scrollToSection(e, 'como-funciona')}>
                  Cómo Funciona
                </Nav.Link>
              </Nav>
              <Nav className="ms-auto align-items-md-center gap-2">
                <Nav.Link href="/login">Iniciar Sesión</Nav.Link>
                <Nav.Link href="/account/register" className="parkiox-nav-cta">
                  Registrarse
                </Nav.Link>
              </Nav>
            </>
          ) : (
            <Nav className="ms-auto align-items-md-center gap-1">
              <Home />

              {effectiveRole === 'ROLE_ADMIN' && <EntitiesMenu />}

              {effectiveRole === 'ROLE_ARRENDADOR' && (
                <>
                  <Nav.Link as={Link} to="/sitio">
                    Mis Parqueaderos
                  </Nav.Link>
                  <Nav.Link as={Link} to="/historial">
                    Historial
                  </Nav.Link>
                  <Nav.Link as={Link} to="/account/settings">
                    Perfil
                  </Nav.Link>
                </>
              )}

              {effectiveRole === 'ROLE_ARRENDATARIO' && (
                <>
                  <Nav.Link as={Link} to="/vehiculo">
                    Mis Vehículos
                  </Nav.Link>
                  <Nav.Link as={Link} to="/historial">
                    Historial
                  </Nav.Link>
                  <Nav.Link as={Link} to="/reserva">
                    Mis Reservas
                  </Nav.Link>
                  <Nav.Link as={Link} to="/account/settings">
                    Perfil
                  </Nav.Link>
                </>
              )}

              {hasBothRoles && (
                <NavDropdown
                  title={activeRole === 'ROLE_ARRENDADOR' ? 'Modo: Arrendador' : 'Modo: Arrendatario'}
                  id="role-switcher-menu"
                  data-cy="roleSwitcher"
                >
                  <NavDropdown.Item active={activeRole === 'ROLE_ARRENDADOR'} onClick={() => handleRoleSwitch('ROLE_ARRENDADOR')}>
                    Arrendador (Gestionar sitios)
                  </NavDropdown.Item>
                  <NavDropdown.Item active={activeRole === 'ROLE_ARRENDATARIO'} onClick={() => handleRoleSwitch('ROLE_ARRENDATARIO')}>
                    Arrendatario (Buscar y reservar)
                  </NavDropdown.Item>
                </NavDropdown>
              )}

              {props.isAdmin && <AdminMenu showOpenAPI={props.isOpenAPIEnabled} />}
              <AccountMenu isAuthenticated={props.isAuthenticated} />
            </Nav>
          )}
        </Navbar.Collapse>
      </Navbar>
    </div>
  );
};

export default Header;
// Barra de navegacion superior
