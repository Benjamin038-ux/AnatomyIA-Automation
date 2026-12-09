@CajaNegra @ModuloSeguridad
Feature: CP-MOD-02 Control de Acceso por Roles (Caja Negra)

  @CP-04 @SeguridadRoles
  Scenario: CP-04 Bloqueo de ruta exclusiva de docente para sesion de estudiante
    Given el usuario abre la plataforma AnatomyIA
    And ingresa su correo "tu_estudiante_real@anatomyia.com" y contrasena "tu_clave_real"
    When intenta navegar directamente a la ruta exclusiva de docente
    Then el sistema debe bloquear el acceso a la vista de docente