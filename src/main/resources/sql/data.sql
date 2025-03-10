-- Insert into user_credentials table
INSERT INTO public.user_credentials (email, first_name, last_name, password, role)
VALUES
    ('admin@example.com', 'Admin', 'User', 'admin123', 'ADMIN'),
    ('workshop_owner@example.com', 'John', 'Doe', 'workshop123', 'WORKSHOP_OWNER'),
    ('technician@example.com', 'Jane', 'Smith', 'tech123', 'TECHNICIAN'),
    ('customer@example.com', 'Alice', 'Johnson', 'customer123', 'USER');

-- Insert into admins table
INSERT INTO public.admins (user_id)
VALUES
    (1); -- Assuming the user_id for admin@example.com is 1

-- Insert into customer table
INSERT INTO public.customer (user_id, address, phone)
VALUES
    (4, '123 Main St, Antwerp', '123456789');

-- Insert into e_bike table
INSERT INTO public.e_bike (battery_capacity, battery_max_support, customer_user_id, engine_power_max, engine_power_nominal, mileage, motor_torque, production_date, bike_size, chassis_number, gear, motor_type, power_train)
VALUES
    (5000, 6000, 4, 250, 200, 1000, 80, '2025-03-10', 'Medium', 'XYZ123', 'Shimano', 'Hub', 'Rear');

-- Insert into workshop_owner table
INSERT INTO public.workshop_owner (user_id)
VALUES
    (2); -- Assuming the user_id for workshop_owner@example.com is 2

-- Insert into workshop table
INSERT INTO public.workshop (owner_user_id, location, name)
VALUES
    (2, 'Antwerp', 'Bike Repair Workshop');

-- Insert into technician table
INSERT INTO public.technician (training_date, user_id, workshop_workshop_id)
VALUES
    ('2025-03-01', 3, 1); -- Assuming user_id for technician is 3 and workshop_workshop_id is 1

-- Insert into test_bench table
INSERT INTO public.test_bench (bench_status, workshop_id)
VALUES
    (1, 1); -- Assuming workshop_id is 1

-- Insert into bike_evaluation table first
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temp, battery_voltage, cadence, charge_status, engine, engine_power, horizontal_inclination, load_cell, load_power, roll, roll_torque, status_plug, torque_crank, vertical_inclination, wheel_power, wheel_speed, bike_evaluationid, date_time, test_report_report_id)
VALUES
    (3, 5000, 2.5, 25.5, 48, 80, 1, 250, 500, 10, 5.0, 150, 2.0, 0.5, true, 90, 12.5, 200, 25.0, 1, '2025-03-10 10:00:00', NULL);

-- Insert into test_report table with the correct foreign key reference to bike_evaluation
INSERT INTO public.test_report (date, pre_test, technician_user_id, total_score, bike_evaluation_bike_evaluationid, bike_evaluation_date_time, ebike_ebike_id, report_id, test_bench_serial_number, work_shop_workshop_id, comments)
VALUES
    ('2025-03-10', true, 3, 85, 1, '2025-03-10 10:00:00', 1, 1, 1, 1, 'Test completed successfully');

-- Now, you can update the bike_evaluation with the test_report_report_id after test_report is inserted
UPDATE public.bike_evaluation
SET test_report_report_id = 1
WHERE bike_evaluationid = 1 AND date_time = '2025-03-10 10:00:00';
