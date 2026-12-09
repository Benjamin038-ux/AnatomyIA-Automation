@CajaNegra @ModuloIA
Feature: CP-MOD-03 Validacion del Asistente de IA (Caja Negra)

  @CP-05 @ParticionInvalida
  Scenario: CP-05 Bloqueo de envio cuando el prompt de consulta esta vacio
    Given el usuario abre la plataforma AnatomyIA
    And ingresa su correo "tu_estudiante_real@anatomyia.com" y contrasena "tu_clave_real"
    When intenta enviar una consulta vacia al asistente IA
    Then el sistema debe impedir el envio y mantener al usuario en la vista de consulta