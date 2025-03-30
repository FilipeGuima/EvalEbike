-- Insert into users
INSERT INTO public.users (user_id, email, first_name, last_name, password, authorized)
VALUES
    (1, 'john.doe@example.com', 'John', 'Doe', 'password123', true),
    (2, 'jane.smith@example.com', 'Jane', 'Smith', 'password456', true),
    (3, 'admin@example.com', 'Admin', 'User', 'admin123', true),
    (4, 'customer1@example.com', 'Alice', 'Johnson', 'customer123', true),
    (5, 'workshop.owner@example.com', 'Bob', 'Brown', 'workshop123', true),
    (6, 'technician1@example.com', 'Charlie', 'Davis', 'technician123', true);

-- Insert into admins
INSERT INTO public.admins (user_id)
VALUES (3);

-- Insert into customer
INSERT INTO public.customer (user_id, address, phone)
VALUES (4, '123 Main St, Springfield', '555-1234');

-- Insert into workshop_owner
INSERT INTO public.workshop_owner (user_id)
VALUES (5);

-- Insert into workshop
INSERT INTO public.workshop (owner_user_id, location, name)
VALUES (5, '456 Elm St, Springfield', 'Bob''s Bike Workshop');

-- Insert into technician
INSERT INTO public.technician (user_id, training_date, workshop_workshop_id)
VALUES (6, '2023-01-15', 1);

-- Insert into e_bike_model
INSERT INTO public.e_bike_model (customer_id, battery_capacity, battery_max_support, engine_power_max, engine_power_nominal, mileage, motor_torque, bike_size, brand, gear, model, motor_type, power_train)
VALUES (4, 5000, 10000, 750, 500, 1000, 50, 'Large','Carrera', '10-speed', 'R 1000','Brushless', 'Mid-drive');

-- Insert into e_bike
INSERT INTO public.e_bike (chassis_number, production_date, customer_user_id, ebike_model_id)
VALUES ('CH123456', '2022-05-01', 4, 1);

-- Insert into test_bench
INSERT INTO public.test_bench (bench_status, creation_date, workshop_id)
VALUES (1, '2023-10-01', 1);

-- -- Insert into bike_evaluation
-- INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temp, battery_voltage, cadence, charge_status, engine, engine_power, horizontal_inclination, load_cell, load_power, roll, roll_torque, status_plug, torque_crank, vertical_inclination, wheel_power, wheel_speed, bike_evaluationid, date_time)
-- VALUES (3, 5000, 2.5, 25.0, 48.0, 80.0, 1, 1, 500.0, 5.0, 10.0, 300, 2.0, 15.0, true, 20, 3.0, 400.0, 25.0, 1, '2023-10-05 10:00:00');

-- -- Insert into test_report
-- INSERT INTO public.test_report (date, pre_test, total_score, bike_evaluation_bike_evaluationid, bike_evaluation_date_time, ebike_ebike_id, technician_user_id, test_bench_serial_number, work_shop_workshop_id, comments)
-- VALUES ('2023-10-05', true, 95, 1, '2023-10-05 10:00:00', 1, 6, 1, 1, 'Excellent performance');

-- Insert into test
INSERT INTO public.test (ebike_id, pre_test, test_bench_id, technician_id, date, status)
VALUES (1, true, 1, 6, '2023-10-05', 'NOT_STARTED');

-- -- Update bike_evaluation to link to test_report
-- UPDATE public.bike_evaluation
-- SET test_report_report_id = 1
-- WHERE bike_evaluationid = 1 AND date_time = '2023-10-05 10:00:00';

-- Insert into users (adding 5 new customers)
INSERT INTO public.users (user_id, email, first_name, last_name, password, authorized)
VALUES
    (7, 'david.wilson@example.com', 'David', 'Wilson', 'customer789', true),
    (8, 'emily.clark@example.com', 'Emily', 'Clark', 'customer234', true),
    (9, 'frank.miller@example.com', 'Frank', 'Miller', 'customer567', true),
    (10, 'grace.hall@example.com', 'Grace', 'Hall', 'customer890', true),
    (11, 'henry.lewis@example.com', 'Henry', 'Lewis', 'customer321', true);

-- Insert into customers (matching new users)
INSERT INTO public.customer (user_id, address, phone)
VALUES
    (7, '789 Pine St, Springfield', '555-5678'),
    (8, '321 Oak St, Springfield', '555-8765'),
    (9, '654 Maple Ave, Springfield', '555-4321'),
    (10, '987 Cedar Rd, Springfield', '555-6789'),
    (11, '246 Birch Ln, Springfield', '555-1357');
