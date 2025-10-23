DELETE FROM movimiento;
DELETE FROM cuenta;
DELETE FROM cliente_view;

INSERT INTO cliente_view (cliente_id, estado, nombre)
VALUES ('C001', true, 'Cliente Test');
