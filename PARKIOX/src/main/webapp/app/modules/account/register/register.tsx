import React, { useEffect, useState } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isEmail } from 'react-jhipster';
import { Link } from 'react-router';
import { toast } from 'react-toastify';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import PasswordStrengthBar from 'app/shared/layout/password/password-strength-bar';

import { handleRegister, reset } from './register.reducer';

const ARRENDATARIO_BENEFICIOS = [
  'Búsqueda ilimitada de parqueaderos',
  'Reservas instantáneas y confirmadas',
  'Gestión de múltiples vehículos',
  'Historial completo de reservas',
  'Sistema de favoritos',
  'Pago seguro con PSE',
];

const ARRENDADOR_BENEFICIOS = [
  'Publica múltiples parqueaderos',
  'Gestión completa de espacios',
  'Control de vehículos permitidos',
  'Registro de vehículos entrantes',
  'Historial completo de actividad',
  'Recibe pagos de forma segura',
];

const ParkioxPinBadge = () => (
  <svg width="72" height="72" viewBox="0 0 200 200" xmlns="http://www.w3.org/2000/svg" aria-label="Logo Parkiox">
    <defs>
      <linearGradient id="parkioxGoldReg" x1="0%" y1="0%" x2="100%" y2="100%">
        <stop offset="0%" stopColor="#FFF099" />
        <stop offset="45%" stopColor="#F5C430" />
        <stop offset="100%" stopColor="#B8860B" />
      </linearGradient>
    </defs>
    <circle cx="100" cy="100" r="96" fill="#18140A" />
    <circle cx="100" cy="100" r="84" fill="none" stroke="url(#parkioxGoldReg)" strokeWidth="7" />
    <path
      d="M100 38 C73 38 54 57 54 83 C54 114 100 158 100 158 C100 158 146 114 146 83 C146 57 127 38 100 38 Z"
      fill="url(#parkioxGoldReg)"
    />
    <path d="M84 60 H108 L116 68 V84 L108 92 H93 V106 H84 Z M93 68 V84 H105 L108 81 V71 L105 68 Z" fill="#18140A" />
    <path
      d="M88 119 L91 112 H109 L112 119 H115 V128 H112 V131 H108 V128 H92 V131 H88 V128 H85 V119 Z M90 122 A2 2 0 1 0 94 122 A2 2 0 1 0 90 122 Z M106 122 A2 2 0 1 0 110 122 A2 2 0 1 0 106 122 Z"
      fill="#18140A"
    />
  </svg>
);

export const RegisterPage = () => {
  const [password, setPassword] = useState('');
  const [step, setStep] = useState<'select' | 'form'>('select');
  const [selectedRole, setSelectedRole] = useState<'ROLE_ARRENDATARIO' | 'ROLE_ARRENDADOR'>('ROLE_ARRENDATARIO');
  const [submittedRole, setSubmittedRole] = useState<'ROLE_ARRENDATARIO' | 'ROLE_ARRENDADOR' | null>(null);
  const dispatch = useAppDispatch();

  useEffect(
    () => () => {
      dispatch(reset());
    },
    [],
  );

  const handleSelectRole = (role: 'ROLE_ARRENDATARIO' | 'ROLE_ARRENDADOR') => {
    setSelectedRole(role);
    setStep('form');
    globalThis.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleValidSubmit = ({ username, email, firstPassword }: Record<string, any>) => {
    setSubmittedRole(selectedRole);
    dispatch(
      handleRegister({
        login: username,
        email,
        password: firstPassword,
        langKey: 'es',
        authorities: [selectedRole],
      } as any),
    );
  };

  const updatePassword = (event: React.ChangeEvent<HTMLInputElement>) => setPassword(event.target.value);

  const successMessage = useAppSelector(state => state.register.successMessage);

  useEffect(() => {
    if (successMessage) {
      if (submittedRole === 'ROLE_ARRENDADOR') {
        toast.success(
          '¡Solicitud enviada! Revisa tu correo electrónico; revisaremos tu solicitud para activar tu cuenta de Arrendador.',
        );
      } else {
        toast.success('¡Cuenta de Arrendatario creada con éxito! Ya puedes iniciar sesión.');
      }
    }
  }, [successMessage, submittedRole]);

  const inputStyle: React.CSSProperties = {
    backgroundColor: '#181818',
    border: '1px solid rgba(245, 183, 24, 0.45)',
    color: '#f5b718',
    borderRadius: '10px',
    padding: '0.7rem 0.95rem',
  };

  return (
    <div
      style={{
        backgroundColor: '#050505',
        color: '#f5b718',
        minHeight: 'calc(100vh - 120px)',
        margin: '-1.5rem -1rem -1rem -1rem',
        padding: '2.5rem 1.25rem 4rem',
      }}
    >
      <div style={{ maxWidth: '1040px', margin: '0 auto' }}>
        <div className="mb-4">
          {step === 'select' ? (
            <Link to="/" style={{ color: '#f5b718', textDecoration: 'none', fontWeight: 600 }}>
              ← Volver al Inicio
            </Link>
          ) : (
            <button
              type="button"
              onClick={() => setStep('select')}
              className="btn btn-link p-0"
              style={{ color: '#f5b718', textDecoration: 'none', fontWeight: 600 }}
            >
              ← Cambiar tipo de cuenta
            </button>
          )}
        </div>

        {step === 'select' && (
          <>
            <div className="text-center mb-5">
              <div className="mb-3">
                <ParkioxPinBadge />
              </div>
              <h1 id="register-title" data-cy="registerTitle" style={{ color: '#f5b718', fontWeight: 800, fontSize: '2.35rem' }}>
                Únete a PARKIOX
              </h1>
              <p style={{ color: '#c89619', fontSize: '1.05rem', marginBottom: 0 }}>Elige el tipo de cuenta que deseas crear</p>
            </div>

            <Row className="g-4 mb-4">
              <Col md="6">
                <div
                  className="h-100 d-flex flex-column justify-content-between p-4"
                  style={{
                    backgroundColor: '#161616',
                    border: '1px solid rgba(245, 183, 24, 0.5)',
                    borderRadius: '18px',
                  }}
                >
                  <div>
                    <div className="text-center mb-4">
                      <div
                        className="mx-auto mb-3 d-flex align-items-center justify-content-center"
                        style={{
                          width: '68px',
                          height: '68px',
                          borderRadius: '999px',
                          backgroundColor: '#2a220e',
                          fontSize: '1.75rem',
                        }}
                      >
                        👤
                      </div>
                      <h2 style={{ color: '#f5b718', fontWeight: 800, fontSize: '1.65rem' }}>Arrendatario</h2>
                      <p style={{ color: '#c89619', fontSize: '0.95rem' }}>Busca y reserva espacios de estacionamiento</p>
                    </div>

                    <h6 className="fw-bold mb-3" style={{ color: '#f5b718' }}>
                      Beneficios:
                    </h6>
                    <ul className="list-unstyled d-flex flex-column gap-2 mb-4">
                      {ARRENDATARIO_BENEFICIOS.map(item => (
                        <li key={item} style={{ color: '#d9a726', fontSize: '0.95rem' }}>
                          <span style={{ color: '#f5b718', marginRight: '0.5rem' }}>✓</span>
                          {item}
                        </li>
                      ))}
                    </ul>
                  </div>

                  <button
                    type="button"
                    onClick={() => handleSelectRole('ROLE_ARRENDATARIO')}
                    className="w-100 fw-bold py-3"
                    style={{
                      backgroundColor: '#f5b718',
                      color: '#080808',
                      border: 'none',
                      borderRadius: '12px',
                      fontSize: '1rem',
                    }}
                  >
                    Registrarse como Arrendatario
                  </button>
                </div>
              </Col>

              <Col md="6">
                <div
                  className="h-100 d-flex flex-column justify-content-between p-4"
                  style={{
                    backgroundColor: '#161616',
                    border: '1px solid rgba(245, 183, 24, 0.5)',
                    borderRadius: '18px',
                  }}
                >
                  <div>
                    <div className="text-center mb-4">
                      <div
                        className="mx-auto mb-3 d-flex align-items-center justify-content-center"
                        style={{
                          width: '68px',
                          height: '68px',
                          borderRadius: '999px',
                          backgroundColor: '#2a220e',
                          fontSize: '1.75rem',
                        }}
                      >
                        🏢
                      </div>
                      <h2 style={{ color: '#f5b718', fontWeight: 800, fontSize: '1.65rem' }}>Arrendador</h2>
                      <p style={{ color: '#c89619', fontSize: '0.95rem' }}>Publica tu parqueadero y genera ingresos</p>
                    </div>

                    <h6 className="fw-bold mb-3" style={{ color: '#f5b718' }}>
                      Beneficios:
                    </h6>
                    <ul className="list-unstyled d-flex flex-column gap-2 mb-4">
                      {ARRENDADOR_BENEFICIOS.map(item => (
                        <li key={item} style={{ color: '#d9a726', fontSize: '0.95rem' }}>
                          <span style={{ color: '#f5b718', marginRight: '0.5rem' }}>✓</span>
                          {item}
                        </li>
                      ))}
                    </ul>
                  </div>

                  <button
                    type="button"
                    onClick={() => handleSelectRole('ROLE_ARRENDADOR')}
                    className="w-100 fw-bold py-3"
                    style={{
                      backgroundColor: '#f5b718',
                      color: '#080808',
                      border: 'none',
                      borderRadius: '12px',
                      fontSize: '1rem',
                    }}
                  >
                    Registrarse como Arrendador
                  </button>
                </div>
              </Col>
            </Row>

            <div className="text-center mt-4" style={{ color: '#c89619' }}>
              ¿Ya tienes una cuenta?{' '}
              <Link to="/login" style={{ color: '#f5b718', fontWeight: 700, textDecoration: 'none' }}>
                Inicia sesión aquí
              </Link>
            </div>
          </>
        )}

        {step === 'form' && (
          <Row className="justify-content-center">
            <Col md="7" lg="6">
              <div className="d-flex align-items-center gap-3 mb-4">
                <ParkioxPinBadge />
                <div>
                  <h1 style={{ color: '#f5b718', fontWeight: 800, fontSize: '1.75rem', marginBottom: '0.15rem' }}>
                    {selectedRole === 'ROLE_ARRENDADOR' ? 'Registrar Arrendador - PARKIOX' : 'Crear Cuenta - PARKIOX'}
                  </h1>
                  <p style={{ color: '#c89619', marginBottom: 0 }}>
                    {selectedRole === 'ROLE_ARRENDADOR'
                      ? 'Completa tus credenciales para solicitar tu cuenta de parqueadero'
                      : 'Completa tus credenciales de acceso como Arrendatario'}
                  </p>
                </div>
              </div>

              <div
                className="p-4"
                style={{
                  backgroundColor: '#161616',
                  border: '1px solid rgba(245, 183, 24, 0.45)',
                  borderRadius: '18px',
                }}
              >
                <h2 className="mb-3" style={{ color: '#f5b718', fontSize: '1.2rem', fontWeight: 700 }}>
                  Datos de la Cuenta
                </h2>

                <ValidatedForm mode="all" id="register-form" onSubmit={handleValidSubmit}>
                  <ValidatedField
                    name="username"
                    label="Usuario *"
                    placeholder="Nombre de usuario"
                    style={inputStyle}
                    validate={{
                      required: { value: true, message: 'Su nombre de usuario es obligatorio.' },
                      pattern: {
                        value: /^[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$|^[_.@A-Za-z0-9 -]+$/,
                        message: 'Su nombre de usuario no es válido.',
                      },
                      minLength: { value: 1, message: 'Su nombre de usuario debe tener al menos 1 caracter.' },
                      maxLength: { value: 50, message: 'Su nombre de usuario no puede tener más de 50 caracteres.' },
                    }}
                    data-cy="username"
                  />
                  <ValidatedField
                    name="email"
                    label="Correo Electrónico *"
                    placeholder="tu@email.com"
                    type="email"
                    style={inputStyle}
                    validate={{
                      required: { value: true, message: 'Se requiere un correo electrónico.' },
                      minLength: { value: 5, message: 'Se requiere que su correo electrónico tenga por lo menos 5 caracteres' },
                      maxLength: { value: 254, message: 'Su correo electrónico no puede tener más de 254 caracteres' },
                      validate: v => isEmail(v) || 'Su correo electrónico no es válido.',
                    }}
                    data-cy="email"
                  />
                  <ValidatedField
                    name="firstPassword"
                    label="Contraseña *"
                    placeholder="Mínimo 4 caracteres"
                    type="password"
                    style={inputStyle}
                    onChange={updatePassword}
                    validate={{
                      required: { value: true, message: 'Se requiere que ingrese una contraseña.' },
                      minLength: { value: 4, message: 'Se requiere que su contraseña tenga por lo menos 4 caracteres' },
                      maxLength: { value: 50, message: 'Su contraseña no puede tener más de 50 caracteres' },
                    }}
                    data-cy="firstPassword"
                  />
                  <PasswordStrengthBar password={password} />
                  <ValidatedField
                    name="secondPassword"
                    label="Confirmar Contraseña *"
                    placeholder="Repite tu contraseña"
                    type="password"
                    style={inputStyle}
                    validate={{
                      required: { value: true, message: 'Se requiere que confirme la contraseña.' },
                      minLength: { value: 4, message: 'Se requiere que su contraseña de confirmación tenga por lo menos 4 caracteres' },
                      maxLength: { value: 50, message: 'Su contraseña de confirmación no puede tener más de 50 caracteres' },
                      validate: v => v === password || '¡La contraseña y la confirmación de contraseña no coinciden!',
                    }}
                    data-cy="secondPassword"
                  />

                  <div className="d-flex gap-3 mt-4">
                    <button
                      type="button"
                      onClick={() => setStep('select')}
                      className="w-50 fw-bold py-2"
                      style={{
                        backgroundColor: 'transparent',
                        color: '#f5b718',
                        border: '1px solid rgba(245, 183, 24, 0.55)',
                        borderRadius: '12px',
                      }}
                    >
                      Cancelar
                    </button>
                    <Button
                      id="register-submit"
                      type="submit"
                      data-cy="submit"
                      className="w-50 fw-bold py-2"
                      style={{
                        backgroundColor: '#f5b718',
                        color: '#080808',
                        border: 'none',
                        borderRadius: '12px',
                      }}
                    >
                      {selectedRole === 'ROLE_ARRENDADOR' ? 'Solicitar Cuenta' : 'Crear Cuenta'}
                    </Button>
                  </div>
                </ValidatedForm>
              </div>
            </Col>
          </Row>
        )}
      </div>
    </div>
  );
};

export default RegisterPage;
// Formulario de registro de usuarios
