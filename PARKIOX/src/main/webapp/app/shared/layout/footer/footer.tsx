import './footer.scss';

import React from 'react';
import { Col, Row } from 'react-bootstrap';
import { Link } from 'react-router';

const Footer = () => (
  <footer className="parkiox-footer page-content">
    <div className="parkiox-footer-inner">
      <Row className="gy-3 align-items-center">
        <Col md="4">
          <div className="parkiox-footer-brand">PARKIOX</div>
          <p className="parkiox-footer-desc mb-0">
            Conectamos conductores con espacios de parqueo seguros y disponibles en tiempo real.
          </p>
        </Col>
        <Col md="4" className="text-md-center">
          <div className="parkiox-footer-links">
            <a href="/#inicio">Inicio</a>
            <a href="/#explorar">Parqueaderos</a>
            <Link to="/account/register">Regístrate</Link>
          </div>
        </Col>
        <Col md="4" className="text-md-end">
          <div className="parkiox-footer-copy">© 2026 Parkiox</div>
          <small className="parkiox-footer-sub">Proyecto SENA · Todos los derechos reservados</small>
        </Col>
      </Row>
    </div>
  </footer>
);

export default Footer;
// Pie de pagina
