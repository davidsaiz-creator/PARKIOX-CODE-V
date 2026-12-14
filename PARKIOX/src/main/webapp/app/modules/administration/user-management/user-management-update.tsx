import React, { useEffect, useState } from 'react';
import { Button, Col, Form, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm, isEmail } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { faArrowLeft, faSave } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { createUser, getRoles, getUser, reset, updateUser } from './user-management.reducer';

export const UserManagementUpdate = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();

  const { login } = useParams<'login'>();
  const isNew = login === undefined;

  const user = useAppSelector(state => state.userManagement.user);
  const loading = useAppSelector(state => state.userManagement.loading);
  const updating = useAppSelector(state => state.userManagement.updating);
  const updateSuccess = useAppSelector(state => state.userManagement.updateSuccess);
  const authorities = useAppSelector(state => state.userManagement.authorities);

  const [selectedRoles, setSelectedRoles] = useState<string[]>([]);

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getUser(login));
    }
    dispatch(getRoles());
    return () => {
      dispatch(reset());
    };
  }, [login]);

  useEffect(() => {
    if (user && Array.isArray(user.authorities)) {
      setSelectedRoles(user.authorities);
    } else if (isNew) {
      setSelectedRoles([]);
    }
  }, [user, isNew]);

  const handleClose = () => {
    navigate('/admin/user-management');
  };

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const toggleRole = (role: string) => {
    setSelectedRoles(prev => (prev.includes(role) ? prev.filter(r => r !== role) : [...prev, role]));
  };

  const saveUser = values => {
    const payload = {
      ...values,
      authorities: selectedRoles,
    };

    if (isNew) {
      dispatch(createUser(payload));
    } else {
      dispatch(updateUser(payload));
    }
  };

  const availableRoles =
    authorities && authorities.length > 0
      ? authorities
      : ['ROLE_ADMIN', 'ROLE_USER', 'ROLE_ARRENDADOR', 'ROLE_ARRENDATARIO'];

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h1 data-cy="UserManagementCreateUpdateHeading">Crear o editar un usuario</h1>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" onSubmit={saveUser} defaultValues={user}>
              {user.id && (
                <ValidatedField type="text" name="id" data-cy="id" required readOnly label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                type="text"
                name="login"
                data-cy="login"
                label="Login"
                validate={{
                  required: {
                    value: true,
                    message: 'Su nombre de usuario es obligatorio.',
                  },
                  pattern: {
                    value: /^[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$|^[_.@A-Za-z0-9-]+$/,
                    message: 'Su nombre de usuario no es válido.',
                  },
                  minLength: {
                    value: 1,
                    message: 'Su nombre de usuario debe tener al menos 1 caracter.',
                  },
                  maxLength: {
                    value: 50,
                    message: 'Su nombre de usuario no puede tener más de 50 caracteres.',
                  },
                }}
              />
              <ValidatedField
                type="text"
                name="firstName"
                data-cy="firstName"
                label="Nombre"
                validate={{
                  maxLength: {
                    value: 50,
                    message: 'Este campo no puede superar más de 50 caracteres.',
                  },
                }}
              />
              <ValidatedField
                type="text"
                name="lastName"
                data-cy="lastName"
                label="Apellidos"
                validate={{
                  maxLength: {
                    value: 50,
                    message: 'Este campo no puede superar más de 50 caracteres.',
                  },
                }}
              />
              <FormText>This field cannot be longer than 50 characters.</FormText>
              <ValidatedField
                name="email"
                data-cy="email"
                label="Correo electrónico"
                placeholder="Su correo electrónico"
                type="email"
                validate={{
                  required: {
                    value: true,
                    message: 'Se requiere un correo electrónico.',
                  },
                  minLength: {
                    value: 5,
                    message: 'Se requiere que su correo electrónico tenga por lo menos 5 caracteres',
                  },
                  maxLength: {
                    value: 254,
                    message: 'Su correo electrónico no puede tener más de 50 caracteres',
                  },
                  validate: v => isEmail(v) || 'Su correo electrónico no es válido.',
                }}
              />
              <ValidatedField type="checkbox" name="activated" data-cy="activated" check value={true} label="Activado" />

              <Form.Group className="mb-3">
                <Form.Label>Perfiles</Form.Label>
                <div
                  className="d-flex flex-wrap gap-3 p-3 rounded"
                  style={{ backgroundColor: '#121212', border: '1px solid rgba(245, 183, 24, 0.35)' }}
                >
                  {availableRoles.map(role => (
                    <Form.Check
                      key={role}
                      type="checkbox"
                      id={`role-${role}`}
                      label={role}
                      checked={selectedRoles.includes(role)}
                      onChange={() => toggleRole(role)}
                      data-cy={`role-${role}`}
                    />
                  ))}
                </div>
              </Form.Group>

              <Button as={Link as any} to="/admin/user-management" replace variant="info" data-cy="entityCreateCancelButton">
                <FontAwesomeIcon icon={faArrowLeft} />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" type="submit" disabled={updating} data-cy="entityCreateSaveButton">
                <FontAwesomeIcon icon={faSave} />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default UserManagementUpdate;