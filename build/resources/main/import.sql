# Datos de prueba para la base de datos
INSERT INTO notificaciones (destinatario, asunto, mensaje, tipo, estado, fecha_creacion, intentos_envio) 
VALUES ('test@example.com', 'Bienvenido al sistema', 'Gracias por registrarte en nuestro sistema de notificaciones', 'EMAIL', 'ENVIADO', CURRENT_TIMESTAMP, 1);

INSERT INTO notificaciones (destinatario, asunto, mensaje, tipo, estado, fecha_creacion, intentos_envio) 
VALUES ('+1234567890', 'Código de verificación', 'Tu código de verificación es: 123456', 'SMS', 'PENDIENTE', CURRENT_TIMESTAMP, 0);

INSERT INTO notificaciones (destinatario, asunto, mensaje, tipo, estado, fecha_creacion, intentos_envio) 
VALUES ('usuario_123', 'Nueva promoción', 'Tienes una nueva promoción disponible en tu cuenta', 'PUSH', 'PENDIENTE', CURRENT_TIMESTAMP, 0);
