import './home.scss';

import React, { useEffect, useState } from 'react';
import { Col, Form, Row } from 'react-bootstrap';
import { Link } from 'react-router';

import { useAppSelector } from 'app/config/store';
import { PARKIOX_ACTIVE_ROLE_KEY, PARKIOX_ROLE_CHANGE_EVENT } from 'app/shared/layout/header/header';

const PREVIEW_PARKING_LOTS = [
  {
    id: 1,
    nombre: 'Centro Comercial Plaza',
    direccion: 'Calle 50 #45-20, Bogotá',
    precio: '$2.500/hora',
    rating: '4.5 (124)',
    espaciosBadge: '15/50 espacios',
    espaciosNum: '15 espacios',
    distancia: '0.8 km',
    categoria: 'Techados',
    tags: ['Techado', 'Seguridad 24/7', 'Cámaras'],
  },
  {
    id: 2,
    nombre: 'Parqueadero Norte',
    direccion: 'Carrera 15 #100-50, Bogotá',
    precio: '$3.000/hora',
    rating: '4.8 (89)',
    espaciosBadge: '8/30 espacios',
    espaciosNum: '8 espacios',
    distancia: '1.2 km',
    categoria: 'Subterráneos',
    tags: ['Subterráneo', 'Vigilancia', 'Acceso fácil'],
  },
  {
    id: 3,
    nombre: 'Parqueadero Central',
    direccion: 'Calle 26 #68-30, Bogotá',
    precio: '$2.000/hora',
    rating: '4.2 (156)',
    espaciosBadge: '25/80 espacios',
    espaciosNum: '25 espacios',
    distancia: '2.1 km',
    categoria: 'Garajes',
    tags: ['Garaje', 'Lavado', 'Seguro'],
  },
  {
    id: 4,
    nombre: 'Parqueo Calle 100',
    direccion: 'Calle 100 #15-20, Bogotá',
    precio: '$3.500/hora',
    rating: '4.2',
    espaciosBadge: '8/40 espacios',
    espaciosNum: '8 espacios',
    distancia: '0.5 km',
    categoria: 'Calle',
    tags: ['Calle', 'Económico', 'Acceso rápido'],
  },
  {
    id: 5,
    nombre: 'Parqueadero Chapinero',
    direccion: 'Cra 5 #60-15, Bogotá',
    precio: '$5.500/hora',
    rating: '4.5',
    espaciosBadge: '32/60 espacios',
    espaciosNum: '32 espacios',
    distancia: '1.8 km',
    categoria: 'Garajes',
    tags: ['Garaje', 'Moderno', 'Vigilancia'],
  },
  {
    id: 6,
    nombre: 'Parqueadero Autopista',
    direccion: 'Av. 170 #20-30, Bogotá',
    precio: '$4.500/hora',
    rating: '4.7',
    espaciosBadge: '65/120 espacios',
    espaciosNum: '65 espacios',
    distancia: '3.8 km',
    categoria: 'Techados',
    tags: ['Techado', 'Amplio', 'Seguro'],
  },
];

const ARRENDADOR_RESERVAS_RECIENTES = [
  { id: 1, usuario: 'Juan Pérez', detalle: '2026-02-24 · 09:00 · 3h', total: '$15.000', estado: 'Activa' },
  { id: 2, usuario: 'María González', detalle: '2026-02-24 · 14:00 · 2h', total: '$10.000', estado: 'Activa' },
  { id: 3, usuario: 'Carlos Rodríguez', detalle: '2026-02-23 · 10:00 · 4h', total: '$20.000', estado: 'Completada' },
];

const ARRENDADOR_TIPOS_VEHICULO = [
  { nombre: 'Carros', desc: 'Vehículos tipo automóvil', activo: true },
  { nombre: 'Motos', desc: 'Motocicletas', activo: true },
  { nombre: 'Camionetas', desc: 'SUVs y camionetas', activo: true },
  { nombre: 'Camiones', desc: 'Vehículos de carga', activo: false },
  { nombre: 'Bicicletas', desc: 'Bicicletas convencionales y eléctricas', activo: false },
];

const ARRENDADOR_VEHICULOS_EN_SITIO = [
  { placa: 'ABC123', tipo: 'Carro', marca: 'Toyota', modelo: 'Corolla', color: 'Azul', fecha: '23 feb', entrada: '09:00', salida: '12:00' },
  { placa: 'DEF456', tipo: 'Moto', marca: 'Honda', modelo: 'CBR500R', color: 'Rojo', fecha: '23 feb', entrada: '14:00', salida: '16:00' },
  { placa: 'GHI789', tipo: 'Camioneta', marca: 'Ford', modelo: 'Ranger', color: 'Negro', fecha: '22 feb', entrada: '10:00', salida: '14:00' },
];

const ParkioxLogoMark = ({ size = 148 }: { size?: number }) => (
  <svg width={size} height={size} viewBox="0 0 200 200" xmlns="http://www.w3.org/2000/svg" aria-label="Logo Parkiox">
    <defs>
      <linearGradient id="parkioxGoldHome" x1="0%" y1="0%" x2="100%" y2="100%">
        <stop offset="0%" stopColor="#FFF099" />
        <stop offset="45%" stopColor="#F5C430" />
        <stop offset="100%" stopColor="#B8860B" />
      </linearGradient>
    </defs>
    <circle cx="100" cy="100" r="96" fill="#231D0E" />
    <circle cx="100" cy="100" r="82" fill="none" stroke="url(#parkioxGoldHome)" strokeWidth="7" />
    <path
      d="M100 38 C73 38 54 57 54 83 C54 114 100 158 100 158 C100 158 146 114 146 83 C146 57 127 38 100 38 Z"
      fill="url(#parkioxGoldHome)"
    />
    <path d="M62 78 C64 56 80 44 100 44 C118 44 132 54 137 72 C116 66 84 68 62 78 Z" fill="#FFFFFF" opacity="0.28" />
    <path d="M84 60 H108 L116 68 V84 L108 92 H93 V106 H84 Z M93 68 V84 H105 L108 81 V71 L105 68 Z" fill="#231D0E" />
    <path
      d="M88 119 L91 112 H109 L112 119 H115 V128 H112 V131 H108 V128 H92 V131 H88 V128 H85 V119 Z M90 122 A2 2 0 1 0 94 122 A2 2 0 1 0 90 122 Z M106 122 A2 2 0 1 0 110 122 A2 2 0 1 0 106 122 Z"
      fill="#231D0E"
    />
  </svg>
);

export const Home = () => {
  const account = useAppSelector(state => state.authentication.account);
  const authorities: string[] = account?.authorities ?? [];
  const isAdmin = authorities.includes('ROLE_ADMIN');
  const hasArrendador = authorities.includes('ROLE_ARRENDADOR');
  const hasArrendatario = authorities.includes('ROLE_ARRENDATARIO');

  const [searchTerm, setSearchTerm] = useState('');
  const [arrendatarioTab, setArrendatarioTab] = useState<'buscar' | 'favoritos'>('buscar');
  const [selectedCategory, setSelectedCategory] = useState<string>('Todos');
  const [favorites, setFavorites] = useState<number[]>([]);
  const [tiposPermitidos, setTiposPermitidos] = useState<Record<string, boolean>>(() =>
    ARRENDADOR_TIPOS_VEHICULO.reduce((acc, item) => ({ ...acc, [item.nombre]: item.activo }), {}),
  );
  const [activeRole, setActiveRole] = useState<string | null>(() => localStorage.getItem(PARKIOX_ACTIVE_ROLE_KEY));

  useEffect(() => {
    const onRoleChange = (event: Event) => {
      const customEvent = event as CustomEvent<string>;
      setActiveRole(customEvent.detail);
    };
    globalThis.addEventListener(PARKIOX_ROLE_CHANGE_EVENT, onRoleChange);
    return () => globalThis.removeEventListener(PARKIOX_ROLE_CHANGE_EVENT, onRoleChange);
  }, []);

  const effectiveRole = isAdmin
    ? 'ROLE_ADMIN'
    : hasArrendador && hasArrendatario
      ? activeRole || 'ROLE_ARRENDADOR'
      : hasArrendador
        ? 'ROLE_ARRENDADOR'
        : hasArrendatario
          ? 'ROLE_ARRENDATARIO'
          : null;

  const toggleFavorite = (id: number) => {
    setFavorites(prev => (prev.includes(id) ? prev.filter(item => item !== id) : [...prev, id]));
  };

  const toggleTipoVehiculo = (nombre: string) => {
    setTiposPermitidos(prev => ({ ...prev, [nombre]: !prev[nombre] }));
  };

  const filteredLots = PREVIEW_PARKING_LOTS.filter(lot => {
    const matchesQuery =
      lot.nombre.toLowerCase().includes(searchTerm.toLowerCase()) ||
      lot.direccion.toLowerCase().includes(searchTerm.toLowerCase());
    const matchesCategory = selectedCategory === 'Todos' || lot.categoria === selectedCategory;
    const matchesFav = arrendatarioTab === 'buscar' || favorites.includes(lot.id);
    return matchesQuery && matchesCategory && matchesFav;
  });

  // 1. VISTA ADMIN
  if (account?.login && effectiveRole === 'ROLE_ADMIN') {
    return (
      <div className="parkiox-page">
        <section className="parkiox-section-dark">
          <div className="parkiox-container">
            <div
              className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4 pb-3"
              style={{ borderBottom: '1px solid rgba(245, 183, 24, 0.25)' }}
            >
              <div>
                <h1 className="parkiox-section-title mb-1">Panel de Administración - PARKIOX</h1>
                <p className="parkiox-section-subtitle mb-0">Supervisa usuarios, cuentas, parqueaderos y operación general</p>
              </div>
              <div className="d-flex flex-wrap gap-2">
                <Link to="/admin/user-management" className="btn-parkiox-gold">
                  Usuarios
                </Link>
                <Link to="/cuenta" className="btn-parkiox-outline">
                  Cuentas
                </Link>
                <Link to="/sitio" className="btn-parkiox-outline">
                  Sitios
                </Link>
                <Link to="/reserva" className="btn-parkiox-outline">
                  Reservas
                </Link>
                <Link to="/pago" className="btn-parkiox-outline">
                  Pagos
                </Link>
              </div>
            </div>

            <Row className="g-3 mb-4">
              <Col sm="6" lg="3">
                <div className="parkiox-card">
                  <div className="parkiox-card-text mb-1">Usuarios y Cuentas</div>
                  <div className="parkiox-kpi-value">Roles JWT</div>
                  <small className="parkiox-card-text">Admin · Arrendador · Arrendatario</small>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card">
                  <div className="parkiox-card-text mb-1">Parqueaderos Registrados</div>
                  <div className="parkiox-kpi-value">Sitios & Espacios</div>
                  <small className="parkiox-card-text">Control de tarifas y horarios</small>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card">
                  <div className="parkiox-card-text mb-1">Operación y Accesos</div>
                  <div className="parkiox-kpi-value">Entradas/Salidas</div>
                  <small className="parkiox-card-text">Auditoría de actividad</small>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card">
                  <div className="parkiox-card-text mb-1">Calidad y Reseñas</div>
                  <div className="parkiox-kpi-value">Reseñas</div>
                  <small className="parkiox-card-text">Moderación y soporte</small>
                </div>
              </Col>
            </Row>

            <div className="parkiox-card">
              <h2 className="parkiox-card-title mb-3">Módulos de Administración</h2>
              <Row className="g-3">
                <Col md="4">
                  <Link to="/admin/user-management" className="btn-parkiox-gold w-100">
                    Gestionar Usuarios y Autoridades
                  </Link>
                </Col>
                <Col md="4">
                  <Link to="/espacio" className="btn-parkiox-outline w-100">
                    Supervisar Espacios y Tarifas
                  </Link>
                </Col>
                <Col md="4">
                  <Link to="/registro-entrada-salida" className="btn-parkiox-outline w-100">
                    Ver Entradas y Salidas
                  </Link>
                </Col>
              </Row>
            </div>
          </div>
        </section>
      </div>
    );
  }

  // 2. VISTA ARRENDADOR
  if (account?.login && effectiveRole === 'ROLE_ARRENDADOR') {
    return (
      <div className="parkiox-page">
        <section className="parkiox-section-dark">
          <div className="parkiox-container">
            <div
              className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4 pb-3"
              style={{ borderBottom: '1px solid rgba(245, 183, 24, 0.25)' }}
            >
              <div>
                <h1 className="parkiox-section-title mb-0">Panel de Control - PARKIOX</h1>
                <p className="parkiox-section-subtitle mb-0">Gestiona tu parqueadero</p>
              </div>
              <div className="d-flex flex-wrap gap-2">
                <Link to="/sitio" className="btn-parkiox-outline">
                  📍 Mis Parqueaderos
                </Link>
                <Link to="/historial" className="btn-parkiox-outline">
                  🕒 Historial
                </Link>
                <Link to="/account/settings" className="btn-parkiox-outline">
                  👤 Perfil
                </Link>
              </div>
            </div>

            <Row className="g-3 mb-4">
              <Col sm="6" lg="3">
                <div className="parkiox-card d-flex justify-content-between align-items-center">
                  <div>
                    <div className="parkiox-card-text mb-1">Espacios Disponibles</div>
                    <div className="parkiox-kpi-value">75</div>
                  </div>
                  <span className="fs-2">👥</span>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card d-flex justify-content-between align-items-center">
                  <div>
                    <div className="parkiox-card-text mb-1">Ocupación</div>
                    <div className="parkiox-kpi-value">38%</div>
                  </div>
                  <span className="fs-2">📅</span>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card d-flex justify-content-between align-items-center">
                  <div>
                    <div className="parkiox-card-text mb-1">Ingresos Hoy</div>
                    <div className="parkiox-kpi-value">$25.000</div>
                  </div>
                  <span className="fs-2">$</span>
                </div>
              </Col>
              <Col sm="6" lg="3">
                <div className="parkiox-card d-flex justify-content-between align-items-center">
                  <div>
                    <div className="parkiox-card-text mb-1">Reservas Activas</div>
                    <div className="parkiox-kpi-value">2</div>
                  </div>
                  <span className="fs-2">🕒</span>
                </div>
              </Col>
            </Row>

            <div className="parkiox-card mb-4">
              <div className="d-flex flex-wrap justify-content-between align-items-center gap-2 mb-3">
                <h2 className="parkiox-card-title mb-0">Información del Parqueadero</h2>
                <div className="d-flex gap-2">
                  <Link to="/sitio" className="btn-parkiox-outline py-1 px-3">
                    ✎ Editar
                  </Link>
                  <Link to="/sitio" className="btn btn-danger fw-bold py-1 px-3" style={{ borderRadius: '10px' }}>
                    🗑 Eliminar
                  </Link>
                </div>
              </div>
              <Row className="gy-3">
                <Col md="6">
                  <small className="parkiox-card-text d-block">Nombre</small>
                  <strong style={{ color: '#f5b718' }}>Parqueadero Centro</strong>
                </Col>
                <Col md="6">
                  <small className="parkiox-card-text d-block">Dirección</small>
                  <strong style={{ color: '#f5b718' }}>Calle 123 #45-67, Centro</strong>
                </Col>
                <Col md="6">
                  <small className="parkiox-card-text d-block">Horario</small>
                  <strong style={{ color: '#f5b718' }}>06:00 - 22:00</strong>
                </Col>
                <Col md="6">
                  <small className="parkiox-card-text d-block">Tarifas</small>
                  <strong style={{ color: '#f5b718' }}>$5000/hr - $30000/día</strong>
                </Col>
                <Col md="6">
                  <small className="parkiox-card-text d-block">Capacidad Total</small>
                  <strong style={{ color: '#f5b718' }}>120 espacios</strong>
                </Col>
                <Col md="6">
                  <small className="parkiox-card-text d-block">Disponibles</small>
                  <strong style={{ color: '#f5b718' }}>75 espacios</strong>
                </Col>
              </Row>
            </div>

            <div className="parkiox-card mb-4">
              <h2 className="parkiox-card-title mb-3">Reservas Recientes</h2>
              <div className="d-flex flex-column gap-3">
                {ARRENDADOR_RESERVAS_RECIENTES.map(res => (
                  <div
                    key={res.id}
                    className="p-3 rounded-3 d-flex justify-content-between align-items-center"
                    style={{ backgroundColor: '#121212', border: '1px solid rgba(245, 183, 24, 0.2)' }}
                  >
                    <div>
                      <div className="fw-bold" style={{ color: '#f5b718' }}>
                        {res.usuario}
                      </div>
                      <small className="parkiox-card-text">{res.detalle}</small>
                    </div>
                    <div className="text-end">
                      <div className="fw-bold" style={{ color: '#f5b718' }}>
                        {res.total}
                      </div>
                      <span className="parkiox-tag">{res.estado}</span>
                    </div>
                  </div>
                ))}
              </div>
            </div>

            <div className="parkiox-card mb-4">
              <h2 className="parkiox-card-title mb-3">🚘 Tipos de Vehículos Permitidos</h2>
              <div className="d-flex flex-column gap-2">
                {ARRENDADOR_TIPOS_VEHICULO.map(tipo => (
                  <div
                    key={tipo.nombre}
                    className="p-3 rounded-3 d-flex justify-content-between align-items-center"
                    style={{ backgroundColor: '#121212', border: '1px solid rgba(245, 183, 24, 0.2)' }}
                  >
                    <div>
                      <div className="fw-bold" style={{ color: '#f5b718' }}>
                        {tipo.nombre}
                      </div>
                      <small className="parkiox-card-text">{tipo.desc}</small>
                    </div>
                    <Form.Check
                      type="checkbox"
                      checked={Boolean(tiposPermitidos[tipo.nombre])}
                      onChange={() => toggleTipoVehiculo(tipo.nombre)}
                      aria-label={tipo.nombre}
                    />
                  </div>
                ))}
              </div>
            </div>

            <div className="parkiox-card">
              <h2 className="parkiox-card-title mb-3">👥 Vehículos en el Parqueadero</h2>
              <div className="d-flex flex-column gap-3">
                {ARRENDADOR_VEHICULOS_EN_SITIO.map(veh => (
                  <div
                    key={veh.placa}
                    className="p-3 rounded-3"
                    style={{ backgroundColor: '#121212', border: '1px solid rgba(245, 183, 24, 0.2)' }}
                  >
                    <div className="fw-bold fs-5" style={{ color: '#f5b718' }}>
                      {veh.placa}
                    </div>
                    <div className="parkiox-card-text mb-2">{veh.tipo}</div>
                    <Row className="gy-1 small mb-2">
                      <Col sm="6">
                        <span className="parkiox-card-text">Marca: </span>
                        <strong style={{ color: '#f5b718' }}>{veh.marca}</strong>
                      </Col>
                      <Col sm="6">
                        <span className="parkiox-card-text">Modelo: </span>
                        <strong style={{ color: '#f5b718' }}>{veh.modelo}</strong>
                      </Col>
                      <Col sm="6">
                        <span className="parkiox-card-text">Color: </span>
                        <strong style={{ color: '#f5b718' }}>{veh.color}</strong>
                      </Col>
                      <Col sm="6">
                        <span className="parkiox-card-text">Fecha: </span>
                        <strong style={{ color: '#f5b718' }}>{veh.fecha}</strong>
                      </Col>
                    </Row>
                    <div className="d-flex gap-4 small" style={{ color: '#f5b718' }}>
                      <span>🕒 Entrada: {veh.entrada}</span>
                      <span>🕒 Salida: {veh.salida}</span>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </section>
      </div>
    );
  }

  // 3. VISTA ARRENDATARIO
  if (account?.login) {
    return (
      <div className="parkiox-page">
        <section className="parkiox-section-dark">
          <div className="parkiox-container">
            <div
              className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4 pb-3"
              style={{ borderBottom: '1px solid rgba(245, 183, 24, 0.25)' }}
            >
              <div>
                <h1 className="parkiox-section-title mb-0">PARKIOX</h1>
                <p className="parkiox-section-subtitle mb-0">Encuentra el mejor lugar para tu vehículo</p>
              </div>
              <div className="d-flex flex-wrap gap-2">
                <Link to="/vehiculo" className="btn-parkiox-outline py-2 px-3">
                  🚗 Mis Vehículos
                </Link>
                <Link to="/historial" className="btn-parkiox-outline py-2 px-3">
                  🕒 Historial
                </Link>
                <Link to="/reserva" className="btn-parkiox-outline py-2 px-3">
                  📅 Mis Reservas
                </Link>
                <Link to="/account/settings" className="btn-parkiox-outline py-2 px-3">
                  👤 Perfil
                </Link>
              </div>
            </div>

            <Row className="g-3 mb-3">
              <Col sm="6">
                <button
                  type="button"
                  className={arrendatarioTab === 'buscar' ? 'btn-parkiox-gold w-100' : 'btn-parkiox-outline w-100'}
                  onClick={() => setArrendatarioTab('buscar')}
                >
                  🔍 Buscar Parqueaderos
                </button>
              </Col>
              <Col sm="6">
                <button
                  type="button"
                  className={arrendatarioTab === 'favoritos' ? 'btn-parkiox-gold w-100' : 'btn-parkiox-outline w-100'}
                  onClick={() => setArrendatarioTab('favoritos')}
                >
                  ♡ Favoritos ({favorites.length})
                </button>
              </Col>
            </Row>

            <Form.Control
              type="text"
              className="parkiox-search-input mb-3"
              placeholder="Buscar por ubicación, nombre o dirección..."
              value={searchTerm}
              onChange={e => setSearchTerm(e.target.value)}
            />

            <div className="d-flex flex-wrap gap-2 mb-4">
              {['Todos', 'Garajes', 'Techados', 'Subterráneos', 'Calle'].map(cat => (
                <button
                  key={cat}
                  type="button"
                  className={selectedCategory === cat ? 'btn-parkiox-gold py-1 px-3' : 'parkiox-chip py-1 px-3'}
                  onClick={() => setSelectedCategory(cat)}
                >
                  {cat}
                </button>
              ))}
            </div>

            <h2 className="parkiox-card-title mb-3">
              {filteredLots.length} {arrendatarioTab === 'favoritos' ? 'parqueaderos favoritos' : 'parqueaderos disponibles'}
            </h2>

            <Row className="g-4">
              {filteredLots.map(lot => {
                const isFav = favorites.includes(lot.id);
                return (
                  <Col md="4" key={lot.id}>
                    <div className="parkiox-card d-flex flex-column justify-content-between">
                      <div>
                        <div className="d-flex justify-content-between align-items-center mb-3">
                          <span className="parkiox-tag">{lot.espaciosNum}</span>
                          <div className="d-flex align-items-center gap-2">
                            <span className="parkiox-tag">★ {lot.rating}</span>
                            <button
                              type="button"
                              onClick={() => toggleFavorite(lot.id)}
                              className="btn btn-sm p-1"
                              style={{ color: '#f5b718', background: '#121212', borderRadius: '999px' }}
                              aria-label="Favorito"
                            >
                              {isFav ? '♥' : '♡'}
                            </button>
                          </div>
                        </div>

                        <h3 className="parkiox-card-title">{lot.nombre}</h3>
                        <p className="parkiox-card-text mb-3">📍 {lot.direccion}</p>

                        <div className="d-flex justify-content-between align-items-center mb-3">
                          <small style={{ color: '#f5b718' }}>➤ {lot.distancia}</small>
                          <strong style={{ color: '#f5b718' }}>{lot.precio}</strong>
                        </div>

                        <div className="d-flex flex-wrap gap-2 mb-3">
                          {lot.tags.map(tag => (
                            <span key={tag} className="parkiox-tag">
                              {tag}
                            </span>
                          ))}
                        </div>
                      </div>

                      <Link to="/reserva/new" className="btn-parkiox-gold w-100">
                        Reservar Espacio
                      </Link>
                    </div>
                  </Col>
                );
              })}
            </Row>
          </div>
        </section>
      </div>
    );
  }

  // 4. VISTA PÚBLICA (sin iniciar sesión)
  return (
    <div className="parkiox-page">
      <section id="inicio" className="parkiox-section-dark">
        <div className="parkiox-container">
          <Row className="align-items-center gy-4">
            <Col lg="8">
              <span className="parkiox-eyebrow">oye, ¿buscas donde parquear? 👋</span>
              <h1 className="parkiox-hero-title">
                parkea sin
                <br />
                complicaciones
              </h1>
              <p className="parkiox-hero-subtitle">encuentra parqueadero cerca, reserva rápido y listo. sin vueltas.</p>
              <div className="d-flex flex-wrap gap-3">
                <a href="#explorar" className="btn-parkiox-gold">
                  buscar parqueadero
                </a>
                <Link to="/account/register" className="btn-parkiox-outline">
                  registrarme
                </Link>
              </div>
            </Col>
            <Col lg="4" className="text-center">
              <ParkioxLogoMark size={148} />
            </Col>
          </Row>

          <div className="parkiox-stats-bar">
            <div>
              <div className="parkiox-stat-value">500+</div>
              <div className="parkiox-stat-label">parqueaderos</div>
            </div>
            <div>
              <div className="parkiox-stat-value">10k+</div>
              <div className="parkiox-stat-label">usuarios</div>
            </div>
            <div>
              <div className="parkiox-stat-value">4.8 ★</div>
              <div className="parkiox-stat-label">calificación</div>
            </div>
          </div>
        </div>
      </section>

      <section className="parkiox-section-card">
        <div className="parkiox-container">
          <h2 className="parkiox-section-title">¿por qué PARKIOX?</h2>
          <p className="parkiox-section-subtitle">básicamente porque es fácil</p>
          <Row className="g-4">
            <Col md="6">
              <div className="parkiox-card">
                <div className="mb-2 fs-4">🔍</div>
                <h3 className="parkiox-card-title">búsqueda fácil</h3>
                <p className="parkiox-card-text">encuentra en segundos, sin dolores de cabeza</p>
              </div>
            </Col>
            <Col md="6">
              <div className="parkiox-card">
                <div className="mb-2 fs-4">🛡️</div>
                <h3 className="parkiox-card-title">seguro</h3>
                <p className="parkiox-card-text">parqueaderos verificados, no te preocupes</p>
              </div>
            </Col>
            <Col md="6">
              <div className="parkiox-card">
                <div className="mb-2 fs-4">💳</div>
                <h3 className="parkiox-card-title">paga con PSE</h3>
                <p className="parkiox-card-text">fácil, rápido, sin efectivo</p>
              </div>
            </Col>
            <Col md="6">
              <div className="parkiox-card">
                <div className="mb-2 fs-4">⚡</div>
                <h3 className="parkiox-card-title">reserva ya</h3>
                <p className="parkiox-card-text">confirmas en segundos, no en horas</p>
              </div>
            </Col>
          </Row>
        </div>
      </section>

      <section className="parkiox-section-dark">
        <div className="parkiox-container">
          <h2 className="parkiox-section-title">¿quién eres tú?</h2>
          <p className="parkiox-section-subtitle">elige tu perfil y listo</p>
          <div className="d-flex flex-column gap-4">
            <div className="parkiox-card">
              <div className="d-flex align-items-center gap-3 mb-2">
                <span className="fs-3">👤</span>
                <div>
                  <h3 className="parkiox-card-title mb-0">arrendatario</h3>
                  <small className="parkiox-card-text">necesito parquear mi carro</small>
                </div>
              </div>
              <p className="parkiox-card-text mb-3">
                busca, reserva y paga. así de simple. tienes favoritos, historial y registro de tus vehículos.
              </p>
              <Link to="/account/register" className="btn-parkiox-gold w-100">
                entrar como arrendatario
              </Link>
            </div>

            <div className="parkiox-card">
              <div className="d-flex align-items-center gap-3 mb-2">
                <span className="fs-3">🏢</span>
                <div>
                  <h3 className="parkiox-card-title mb-0">arrendador</h3>
                  <small className="parkiox-card-text">tengo un parqueadero para alquilar</small>
                </div>
              </div>
              <p className="parkiox-card-text mb-3">
                publica tu espacio, define precios y controla quién entra. gana plata extra sin complicarte.
              </p>
              <Link to="/account/register" className="btn-parkiox-gold w-100">
                entrar como arrendador
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* 4. Tipos de vehículos */}
      <section className="parkiox-section-card">
        <div className="parkiox-container">
          <h2 className="parkiox-section-title">¿qué tipo de vehículo tienes?</h2>
          <p className="parkiox-section-subtitle">tenemos espacio para todos</p>
          <div className="d-flex flex-wrap gap-3">
            <span className="parkiox-chip d-inline-flex align-items-center gap-2">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f5b718" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
                <path d="M5 17H3a2 2 0 0 1-2-2v-2l2.5-5.5A2 2 0 0 1 5.3 6h13.4a2 2 0 0 1 1.8 1.5L23 13v2a2 2 0 0 1-2 2h-2" />
                <circle cx="7" cy="17" r="2" />
                <circle cx="17" cy="17" r="2" />
                <path d="M9 17h6" />
              </svg>
              carros
            </span>

            <span className="parkiox-chip d-inline-flex align-items-center gap-2">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f5b718" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
                <circle cx="5.5" cy="17" r="3" />
                <circle cx="18.5" cy="17" r="3" />
                <path d="M15 17h-5l2-5h4l2 3" />
                <path d="M12 12L9.5 7H7" />
                <path d="M14 7h2.5l2 4" />
              </svg>
              motos
            </span>

            <span className="parkiox-chip d-inline-flex align-items-center gap-2">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f5b718" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
                <path d="M4 17H2.5a1.5 1.5 0 0 1-1.5-1.5v-3.5l2.2-5.5A2 2 0 0 1 5.1 5h12.8a2 2 0 0 1 1.8 1.2L22 11.5v4a1.5 1.5 0 0 1-1.5 1.5H19" />
                <circle cx="7" cy="17" r="2" />
                <circle cx="17" cy="17" r="2" />
                <path d="M9 17h6" />
                <path d="M12 5v6" />
              </svg>
              camionetas
            </span>

            <span className="parkiox-chip d-inline-flex align-items-center gap-2">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f5b718" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
                <path d="M14 17H5a2 2 0 0 1-2-2V6a1 1 0 0 1 1-1h10v12Z" />
                <path d="M14 9h4l3 3v3a2 2 0 0 1-2 2h-1" />
                <circle cx="7" cy="17" r="2" />
                <circle cx="17" cy="17" r="2" />
                <path d="M9 17h6" />
              </svg>
              camiones
            </span>

            <span className="parkiox-chip d-inline-flex align-items-center gap-2">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f5b718" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
                <circle cx="5.5" cy="17" r="3.5" />
                <circle cx="18.5" cy="17" r="3.5" />
                <path d="M5.5 17L10 9h5l3.5 8" />
                <path d="M10 9l2 8" />
                <path d="M14 9l1-3h3" />
              </svg>
              bicicletas
            </span>
          </div>
        </div>
      </section>

      <section id="explorar" className="parkiox-section-dark">
        <div className="parkiox-container">
          <div className="text-center mb-4">
            <h2 className="parkiox-hero-title" style={{ fontSize: '2.4rem' }}>
              Explora Parqueaderos Disponibles
            </h2>
            <p className="parkiox-section-subtitle mb-3">Encuentra el espacio perfecto para tu vehículo</p>
            <div className="mx-auto" style={{ maxWidth: '680px' }}>
              <Form.Control
                type="text"
                className="parkiox-search-input mb-3"
                placeholder="Buscar por ubicación, nombre o dirección..."
                value={searchTerm}
                onChange={e => setSearchTerm(e.target.value)}
              />
              <div className="parkiox-banner-notice">
                🔒 Vista previa limitada.{' '}
                <Link to="/account/register" className="fw-bold" style={{ color: '#f5b718' }}>
                  Regístrate gratis
                </Link>{' '}
                para ver todos los parqueaderos y sus detalles completos.
              </div>
            </div>
          </div>

          <div className="d-flex justify-content-between align-items-center mb-3">
            <h3 className="parkiox-card-title mb-0">{filteredLots.length} Parqueaderos Disponibles</h3>
            <span className="parkiox-tag">Vista Limitada</span>
          </div>

          <Row className="g-4 mb-5">
            {filteredLots.slice(0, 3).map(lot => (
              <Col md="4" key={lot.id}>
                <div className="parkiox-card d-flex flex-column justify-content-between">
                  <div>
                    <div className="d-flex justify-content-between align-items-center mb-2">
                      <span className="parkiox-tag">{lot.precio}</span>
                      <span style={{ color: '#f5b718' }}>♡</span>
                    </div>
                    <h4 className="parkiox-card-title">{lot.nombre}</h4>
                    <p className="parkiox-card-text mb-2">📍 {lot.direccion}</p>
                    <div className="d-flex justify-content-between align-items-center mb-3">
                      <small style={{ color: '#f5b718', fontWeight: 700 }}>★ {lot.rating}</small>
                      <small className="parkiox-card-text">{lot.espaciosBadge}</small>
                    </div>
                    <div className="d-flex flex-wrap gap-2 mb-3">
                      {lot.tags.map(tag => (
                        <span key={tag} className="parkiox-tag">
                          {tag}
                        </span>
                      ))}
                    </div>
                  </div>
                  <Link to="/login" className="btn-parkiox-gold w-100">
                    Ver Detalles →
                  </Link>
                </div>
              </Col>
            ))}
          </Row>

          <div className="text-center mb-4">
            <h3 className="parkiox-section-title mb-4">Al Registrarte Obtén Acceso Completo</h3>
            <Row className="g-4">
              <Col md="4">
                <div className="parkiox-card text-center">
                  <div className="fs-3 mb-2">📍</div>
                  <h4 className="parkiox-card-title">Ubicaciones Exactas</h4>
                  <p className="parkiox-card-text">Ve direcciones completas y navega fácilmente hasta tu parqueadero</p>
                </div>
              </Col>
              <Col md="4">
                <div className="parkiox-card text-center">
                  <div className="fs-3 mb-2">🛡️</div>
                  <h4 className="parkiox-card-title">Reservas Seguras</h4>
                  <p className="parkiox-card-text">Realiza reservas garantizadas con pago seguro PSE</p>
                </div>
              </Col>
              <Col md="4">
                <div className="parkiox-card text-center">
                  <div className="fs-3 mb-2">💛</div>
                  <h4 className="parkiox-card-title">Favoritos y Más</h4>
                  <p className="parkiox-card-text">Guarda tus parqueaderos favoritos y accede a funciones exclusivas</p>
                </div>
              </Col>
            </Row>
          </div>
        </div>
      </section>

      <section id="como-funciona" className="parkiox-section-card">
        <div className="parkiox-container">
          <span className="parkiox-eyebrow">oye, te explico rápido 👇</span>
          <h2 className="parkiox-hero-title" style={{ fontSize: '2.5rem' }}>
            cómo funciona PARKIOX
          </h2>
          <p className="parkiox-section-subtitle">básicamente hay dos tipos de usuarios. elige el tuyo.</p>

          <Row className="g-4 mb-5">
            <Col lg="6">
              <div className="parkiox-card d-flex flex-column justify-content-between">
                <div>
                  <h3 className="parkiox-card-title fs-4 mb-1">👤 arrendatario</h3>
                  <p className="parkiox-card-text mb-3">tienes carro (o moto, o lo que sea) y necesitas donde dejarlo.</p>
                  <ul className="list-unstyled d-flex flex-column gap-2 mb-4">
                    <li className="parkiox-card-text">🔍 <strong>búsqueda ilimitada:</strong> busca todos los parqueaderos sin restricciones</li>
                    <li className="parkiox-card-text">⚡ <strong>reserva al instante:</strong> confirmas y te llega el comprobante ya</li>
                    <li className="parkiox-card-text">🚗 <strong>varios vehículos:</strong> registra carro, moto, bici, lo que tengas</li>
                    <li className="parkiox-card-text">❤️ <strong>favoritos:</strong> guarda los que más te gustan</li>
                    <li className="parkiox-card-text">💳 <strong>pago PSE:</strong> fácil y seguro con el banco</li>
                    <li className="parkiox-card-text">📋 <strong>historial:</strong> mira todas tus reservas cuando quieras</li>
                  </ul>
                </div>
                <Link to="/account/register" className="btn-parkiox-gold w-100">
                  quiero ser arrendatario
                </Link>
              </div>
            </Col>

            <Col lg="6">
              <div className="parkiox-card d-flex flex-column justify-content-between">
                <div>
                  <h3 className="parkiox-card-title fs-4 mb-1">🏢 arrendador</h3>
                  <p className="parkiox-card-text mb-3">tienes un parqueadero o espacio disponible y quieres ganar plata extra.</p>
                  <ul className="list-unstyled d-flex flex-column gap-2 mb-4">
                    <li className="parkiox-card-text">💰 <strong>ingresos extras:</strong> gana plata con tu espacio las 24 horas</li>
                    <li className="parkiox-card-text">🛡️ <strong>control total:</strong> tú decides precios y horarios</li>
                    <li className="parkiox-card-text">🚘 <strong>filtro de vehículos:</strong> escoge cuáles vehículos aceptas</li>
                    <li className="parkiox-card-text">🔑 <strong>registro de entradas:</strong> ve quién entra y cuándo</li>
                    <li className="parkiox-card-text">📊 <strong>estadísticas:</strong> revisa tus ganancias y reservas</li>
                    <li className="parkiox-card-text">💳 <strong>cobros seguros:</strong> recibes el pago sin problemas</li>
                  </ul>
                </div>
                <Link to="/account/register" className="btn-parkiox-gold w-100">
                  quiero ser arrendador
                </Link>
              </div>
            </Col>
          </Row>

          <div className="text-center pt-2">
            <span className="parkiox-eyebrow">¿todavía pensando?</span>
            <h3 className="parkiox-hero-title" style={{ fontSize: '2.2rem' }}>
              regístrate ya, es gratis 🎉
            </h3>
            <div className="d-flex flex-wrap justify-content-center gap-3">
              <Link to="/account/register" className="btn-parkiox-gold">
                comenzar ahora
              </Link>
              <a href="#explorar" className="btn-parkiox-outline">
                explorar primero
              </a>
            </div>
          </div>
        </div>
      </section>
    </div>
  );
};

export default Home;
// Pagina de inicio
