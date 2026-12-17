INSERT INTO barbershops (id, name, slug, description, address, phone, email, timezone, active)
VALUES (
    1,
    'Barbería Ónix',
    'barberia-onix',
    'Barbería premium especializada en cortes clásicos, fades contemporáneos y cuidado detallado de la barba.',
    'Av. Reforma 128, Colonia Centro, Ciudad de México',
    '+52 55 1234 5678',
    'hola@barberiaonix.demo',
    'America/Mexico_City',
    TRUE
);

INSERT INTO specialties (id, name, description) VALUES
(1, 'Fade y degradado', 'Transiciones precisas, contornos limpios y lectura de textura capilar.'),
(2, 'Barba clásica', 'Diseño, densidad y mantenimiento de barba según forma del rostro.'),
(3, 'Corte tradicional', 'Tijera, peinado clásico y técnicas atemporales de barbería.'),
(4, 'Navaja y perfilado', 'Acabados a navaja, perfilado de contornos y ritual de toalla caliente.'),
(5, 'Diseño capilar', 'Líneas, figuras y detalles personalizados integrados al corte.');

INSERT INTO barbers (id, barbershop_id, name, slug, bio, photo_url, active) VALUES
(
    1,
    1,
    'Mateo Rivas',
    'mateo-rivas',
    'Especialista en fades de precisión, texturas modernas y asesoría de estilo personalizada.',
    '/images/barbers/mateo-rivas.jpg',
    TRUE
),
(
    2,
    1,
    'Julián Ortega',
    'julian-ortega',
    'Maestro barbero enfocado en arreglo de barba, navaja caliente y acabados clásicos.',
    '/images/barbers/julian-ortega.jpg',
    TRUE
),
(
    3,
    1,
    'Adrián Solís',
    'adrian-solis',
    'Referente en corte tradicional a tijera, perfilado limpio y atención al detalle.',
    '/images/barbers/adrian-solis.jpg',
    TRUE
);

INSERT INTO barber_specialties (barber_id, specialty_id) VALUES
(1, 1),
(1, 5),
(2, 2),
(2, 4),
(3, 3),
(3, 4);

INSERT INTO services (id, barbershop_id, name, description, duration_minutes, price, active) VALUES
(
    1,
    1,
    'Corte Clásico',
    'Consulta de estilo, corte personalizado, lavado y acabado final.',
    30,
    15.00,
    TRUE
),
(
    2,
    1,
    'Fade Premium',
    'Degradado de precisión, definición de contornos y estilizado moderno.',
    45,
    24.00,
    TRUE
),
(
    3,
    1,
    'Arreglo de Barba',
    'Perfilado, control de densidad, navaja y tratamiento hidratante.',
    25,
    12.00,
    TRUE
),
(
    4,
    1,
    'Corte y Barba',
    'Experiencia completa con corte, arreglo de barba y acabado final.',
    65,
    32.00,
    TRUE
),
(
    5,
    1,
    'Perfilado con Navaja',
    'Definición de contornos con navaja, toalla caliente y bálsamo calmante.',
    15,
    8.00,
    TRUE
);

INSERT INTO barber_services (barber_id, service_id) VALUES
(1, 1),
(1, 2),
(2, 3),
(2, 4),
(2, 5),
(3, 1),
(3, 3),
(3, 4);

INSERT INTO business_hours (id, barber_id, day_of_week, start_time, end_time, active) VALUES
(1, 1, 'MONDAY', '10:00', '19:00', TRUE),
(2, 1, 'TUESDAY', '10:00', '19:00', TRUE),
(3, 1, 'WEDNESDAY', '10:00', '19:00', TRUE),
(4, 1, 'THURSDAY', '10:00', '19:00', TRUE),
(5, 1, 'FRIDAY', '10:00', '20:00', TRUE),
(6, 1, 'SATURDAY', '09:00', '15:00', TRUE),
(7, 2, 'TUESDAY', '11:00', '20:00', TRUE),
(8, 2, 'WEDNESDAY', '11:00', '20:00', TRUE),
(9, 2, 'THURSDAY', '11:00', '20:00', TRUE),
(10, 2, 'FRIDAY', '11:00', '20:00', TRUE),
(11, 2, 'SATURDAY', '10:00', '18:00', TRUE),
(12, 3, 'MONDAY', '09:00', '18:00', TRUE),
(13, 3, 'WEDNESDAY', '09:00', '18:00', TRUE),
(14, 3, 'THURSDAY', '09:00', '18:00', TRUE),
(15, 3, 'FRIDAY', '09:00', '18:00', TRUE),
(16, 3, 'SATURDAY', '09:00', '14:00', TRUE);

INSERT INTO admin_users (id, username, email, password_hash, full_name, role, barber_id, active, demo) VALUES
(
    1,
    'admin',
    'admin@barberiaonix.demo',
    '$2a$10$ZYn1ImLywDLzybsZ/JXkiuA3kFMLnGAv1NAiX5UShCcStHpKRybRa',
    'Administrador Demo',
    'ADMIN',
    NULL,
    TRUE,
    TRUE
),
(
    2,
    'mateo',
    'mateo@barberiaonix.demo',
    '$2a$10$AgmeXXgWBAUKmf9r4ObRd..ojtVqKwap2Q.Ih0dbFuJW.D3/2ttKK',
    'Mateo Rivas',
    'BARBER',
    1,
    TRUE,
    TRUE
),
(
    3,
    'julian',
    'julian@barberiaonix.demo',
    '$2a$10$AgmeXXgWBAUKmf9r4ObRd..ojtVqKwap2Q.Ih0dbFuJW.D3/2ttKK',
    'Julián Ortega',
    'BARBER',
    2,
    TRUE,
    TRUE
),
(
    4,
    'adrian',
    'adrian@barberiaonix.demo',
    '$2a$10$AgmeXXgWBAUKmf9r4ObRd..ojtVqKwap2Q.Ih0dbFuJW.D3/2ttKK',
    'Adrián Solís',
    'BARBER',
    3,
    TRUE,
    TRUE
);

SELECT setval(pg_get_serial_sequence('barbershops', 'id'), (SELECT MAX(id) FROM barbershops));
SELECT setval(pg_get_serial_sequence('specialties', 'id'), (SELECT MAX(id) FROM specialties));
SELECT setval(pg_get_serial_sequence('barbers', 'id'), (SELECT MAX(id) FROM barbers));
SELECT setval(pg_get_serial_sequence('services', 'id'), (SELECT MAX(id) FROM services));
SELECT setval(pg_get_serial_sequence('business_hours', 'id'), (SELECT MAX(id) FROM business_hours));
SELECT setval(pg_get_serial_sequence('admin_users', 'id'), (SELECT MAX(id) FROM admin_users));
