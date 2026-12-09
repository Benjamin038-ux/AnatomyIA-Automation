@CajaNegra @ModuloAutenticacion
Feature: CP-MOD-01 Validacion de Autenticacion (Caja Negra)

  @CP-01 @ParticionValida
  Scenario: CP-01 Inicio de sesion exitoso con credenciales validas
    Given el usuario abre la plataforma AnatomyIA
    When ingresa su correo "tu_estudiante_real@anatomyia.com" y contrasena "tu_clave_real"
    Then deberia ingresar al panel principal de AnatomyIA

  @CP-02 @ValorLimite
  Scenario: CP-02 Rechazo de inicio de sesion con contrasena en limite inferior (7 caracteres)
    Given el usuario abre la plataforma AnatomyIA
    When ingresa su correo "tu_estudiante_real@anatomyia.com" y contrasena "1234567"
    Then deberia visualizar un mensaje de error de autenticacion

  @CP-03 @ParticionInvalida
  Scenario: CP-03 Rechazo de inicio de sesion con correo inexistente
    Given el usuario abre la plataforma AnatomyIA
    When ingresa su correo "noexiste@anatomyia.com" y contrasena "ClaveValida123"
    Then deberia visualizar un mensaje de error de autenticacion