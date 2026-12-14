import React from 'react';
import { NavItem, NavLink, NavbarBrand } from 'react-bootstrap';
import { NavLink as Link } from 'react-router';

import { faHome } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import logo from '/content/images/logo-jhipster.png';

export const BrandIcon = props => (
  <div {...props} className="brand-icon" style={{ display: 'inline-flex', alignItems: 'center' }}>
    <svg width="36" height="36" viewBox="0 0 200 200" xmlns="http://www.w3.org/2000/svg" aria-label="Logo Parkiox">
      <defs>
        <linearGradient id="parkioxGoldHeader" x1="0%" y1="0%" x2="100%" y2="100%">
          <stop offset="0%" stopColor="#FFF099" />
          <stop offset="45%" stopColor="#F5C430" />
          <stop offset="100%" stopColor="#B8860B" />
        </linearGradient>
      </defs>
      {/* Fondo circular oscuro */}
      <circle cx="100" cy="100" r="96" fill="#231D0E" />
      {/* Aro exterior dorado */}
      <circle cx="100" cy="100" r="82" fill="none" stroke="url(#parkioxGoldHeader)" strokeWidth="7" />
      {/* Pin de ubicación */}
      <path
        d="M100 38 C73 38 54 57 54 83 C54 114 100 158 100 158 C100 158 146 114 146 83 C146 57 127 38 100 38 Z"
        fill="url(#parkioxGoldHeader)"
      />
      {/* Brillo superior sutil en el pin */}
      <path d="M62 78 C64 56 80 44 100 44 C118 44 132 54 137 72 C116 66 84 68 62 78 Z" fill="#FFFFFF" opacity="0.28" />
      {/* Letra P geométrica */}
      <path
        d="M84 60 H108 L116 68 V84 L108 92 H93 V106 H84 Z M93 68 V84 H105 L108 81 V71 L105 68 Z"
        fill="#231D0E"
      />
      {/* Ícono de carro */}
      <path
        d="M88 119 L91 112 H109 L112 119 H115 V128 H112 V131 H108 V128 H92 V131 H88 V128 H85 V119 Z M90 122 A2 2 0 1 0 94 122 A2 2 0 1 0 90 122 Z M106 122 A2 2 0 1 0 110 122 A2 2 0 1 0 106 122 Z"
        fill="#231D0E"
      />
    </svg>
  </div>
);

export const Brand = () => (
  <NavbarBrand as={Link} to="/" className="brand-logo">
    <BrandIcon />
    <span className="brand-title">Parkiox</span>
    <span className="navbar-version">{VERSION.toLowerCase().startsWith('v') ? VERSION : `v${VERSION}`}</span>
  </NavbarBrand>
);

export const Home = () => (
  <NavItem>
    <NavLink as={Link} to="/" className="d-flex align-items-center">
      <FontAwesomeIcon icon={faHome} />
      <span>Inicio</span>
    </NavLink>
  </NavItem>
);
