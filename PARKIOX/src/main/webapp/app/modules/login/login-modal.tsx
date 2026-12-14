import React from 'react';
import { Alert, Button, Col, Form, Modal, ModalBody, ModalFooter, ModalHeader, Row } from 'react-bootstrap';
import { ValidatedField } from 'react-jhipster';
import { Link } from 'react-router';

import { type FieldError, type FieldValues, useForm } from 'react-hook-form';

export interface ILoginModalProps {
  showModal: boolean;
  loginError: boolean;
  handleLogin: (username: string, password: string, rememberMe: boolean) => void;
  handleClose: () => void;
}

const ParkioxLoginLogo = () => (
  <svg width="64" height="64" viewBox="0 0 200 200" xmlns="http://www.w3.org/2000/svg" aria-label="Logo Parkiox">
    <defs>
      <linearGradient id="parkioxGoldLogin" x1="0%" y1="0%" x2="100%" y2="100%">
        <stop offset="0%" stopColor="#FFF099" />
        <stop offset="45%" stopColor="#F5C430" />
        <stop offset="100%" stopColor="#B8860B" />
      </linearGradient>
    </defs>
    <circle cx="100" cy="100" r="96" fill="#18140A" />
    <circle cx="100" cy="100" r="84" fill="none" stroke="url(#parkioxGoldLogin)" strokeWidth="7" />
    <path
      d="M100 38 C73 38 54 57 54 83 C54 114 100 158 100 158 C100 158 146 114 146 83 C146 57 127 38 100 38 Z"
      fill="url(#parkioxGoldLogin)"
    />
    <path d="M84 60 H108 L116 68 V84 L108 92 H93 V106 H84 Z M93 68 V84 H105 L108 81 V71 L105 68 Z" fill="#18140A" />
    <path
      d="M88 119 L91 112 H109 L112 119 H115 V128 H112 V131 H108 V128 H92 V131 H88 V128 H85 V119 Z M90 122 A2 2 0 1 0 94 122 A2 2 0 1 0 90 122 Z M106 122 A2 2 0 1 0 110 122 A2 2 0 1 0 106 122 Z"
      fill="#18140A"
    />
  </svg>
);

const LoginModal = (props: ILoginModalProps) => {
  const login = ({ username, password, rememberMe }: FieldValues) => {
    props.handleLogin(username, password, rememberMe);
  };

  const {
    handleSubmit,
    register,
    formState: { errors, touchedFields },
  } = useForm({ mode: 'onTouched' });

  const { loginError, handleClose } = props;

  const handleLoginSubmit = e => {
    handleSubmit(login)(e);
  };

  const inputStyle: React.CSSProperties = {
    backgroundColor: '#181818',
    border: '1px solid rgba(245, 183, 24, 0.45)',
    color: '#f5b718',
    borderRadius: '10px',
    padding: '0.68rem 0.95rem',
  };

  return (
    <Modal
      show={props.showModal}
      onHide={handleClose}
      backdrop="static"
      centered
      id="login-page"
      autoFocus={false}
      contentClassName="bg-dark text-warning border border-warning rounded-4"
    >
      <Form onSubmit={handleLoginSubmit} style={{ backgroundColor: '#121212', borderRadius: '16px', color: '#f5b718' }}>
        <ModalHeader
          id="login-title"
          data-cy="loginTitle"
          closeButton
          closeVariant="white"
          style={{
            backgroundColor: '#121212',
            borderBottom: '1px solid rgba(245, 183, 24, 0.25)',
            color: '#f5b718',
          }}
        >
          <div className="d-flex align-items-center gap-3">
            <ParkioxLoginLogo />
            <div>
              <div className="fw-bold fs-4" style={{ color: '#f5b718', lineHeight: 1.1 }}>
                Iniciar Sesión
              </div>
              <small style={{ color: '#c89619', fontWeight: 400 }}>Bienvenido de nuevo a PARKIOX</small>
            </div>
          </div>
        </ModalHeader>

        <ModalBody style={{ backgroundColor: '#121212', padding: '1.5rem' }}>
          <Row>
            <Col md="12">
              {loginError && (
                <Alert
                  variant="danger"
                  data-cy="loginError"
                  style={{
                    backgroundColor: '#2b1111',
                    borderColor: '#dc3545',
                    color: '#ff9b9b',
                    borderRadius: '10px',
                  }}
                >
                  <strong>¡El inicio de sesión ha fallado!</strong> Por favor, revise las credenciales e intente de nuevo.
                </Alert>
              )}
            </Col>
            <Col md="12">
              <ValidatedField
                name="username"
                label="Usuario"
                placeholder="Nombre de usuario"
                required
                autoFocus
                style={inputStyle}
                data-cy="username"
                validate={{ required: 'El nombre de usuario es obligatorio.' }}
                register={register}
                error={errors.username as FieldError}
                isTouched={touchedFields.username}
              />
              <ValidatedField
                name="password"
                type="password"
                label="Contraseña"
                placeholder="Su contraseña"
                required
                style={inputStyle}
                data-cy="password"
                validate={{ required: 'La contraseña es obligatoria.' }}
                register={register}
                error={errors.password as FieldError}
                isTouched={touchedFields.password}
              />
              <ValidatedField
                name="rememberMe"
                type="checkbox"
                check
                label="Recordar mi sesión"
                value={true}
                register={register}
              />
            </Col>
          </Row>

          <div
            className="mt-3 p-3 rounded-3 d-flex flex-column gap-2"
            style={{ backgroundColor: '#181818', border: '1px solid rgba(245, 183, 24, 0.25)', fontSize: '0.92rem' }}
          >
            <div>
              <Link
                to="/account/reset/request"
                data-cy="forgetYourPasswordSelector"
                style={{ color: '#f5b718', textDecoration: 'none', fontWeight: 600 }}
              >
                ¿Ha olvidado su contraseña?
              </Link>
            </div>
            <div style={{ color: '#c89619' }}>
              ¿Aún no tienes una cuenta?{' '}
              <Link to="/account/register" style={{ color: '#f5b718', textDecoration: 'none', fontWeight: 700 }}>
                Regístrate gratis aquí
              </Link>
            </div>
          </div>
        </ModalBody>

        <ModalFooter
          style={{
            backgroundColor: '#121212',
            borderTop: '1px solid rgba(245, 183, 24, 0.25)',
            padding: '1rem 1.5rem',
          }}
        >
          <Button
            type="button"
            onClick={handleClose}
            tabIndex={1}
            style={{
              backgroundColor: 'transparent',
              color: '#f5b718',
              border: '1px solid rgba(245, 183, 24, 0.55)',
              borderRadius: '10px',
              fontWeight: 600,
              padding: '0.55rem 1.25rem',
            }}
          >
            Cancelar
          </Button>
          <Button
            type="submit"
            data-cy="submit"
            style={{
              backgroundColor: '#f5b718',
              color: '#080808',
              border: 'none',
              borderRadius: '10px',
              fontWeight: 700,
              padding: '0.55rem 1.4rem',
            }}
          >
            Iniciar Sesión
          </Button>
        </ModalFooter>
      </Form>
    </Modal>
  );
};

export default LoginModal;
// Ventana con el formulario de ingreso
