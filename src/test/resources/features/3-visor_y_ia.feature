@CajaNegra @ModuloIA
Feature: CP-MOD-03 Validacion del Asistente de IA (Caja Negra)

  @CP-05 @ParticionInvalida
  Scenario: CP-05 Bloqueo de envio cuando el prompt de consulta esta vacio
    Given el usuario abre la plataforma AnatomyIA
    And ingresa su correo "estudiante@universidad.edu" y contrasena "password123"
    When intenta enviar una consulta vacia al asistente IA
    Then el sistema debe impedir el envio y mantener al usuario en la vista de consulta