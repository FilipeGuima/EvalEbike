-- Insert into users
INSERT INTO public.users (user_id, email, first_name, last_name, password, authorized)
VALUES
    (1, 'john.doe@example.com', 'John', 'Doe', '$2a$12$0XuC7UoOmh7mis7735/y/ei7IivifGYsvbUWfyUJvZc2oLv4s2mgS', true),
    (2, 'jane.smith@example.com', 'Jane', 'Smith', '$2a$12$UpShbYh1/zW8LMNy7KqeuemHgYu2xM7cRq4iTdhCBG4.lX7z8Czwq', true),
    (3, 'admin@example.com', 'Admin', 'User', '$2a$12$Ni1.DuO64EvbkDfJAVpyKe.Y4QbmDkadSQJp3AVXe1MvbhyxIRcfq', true),
    (4, 'customer1@example.com', 'Alice', 'Johnson', '$2a$12$3RmK/1nhJuL8M/F.4AKxfexXmOaMo4YGP2paorN9/2xlox2lptbmi', true),
    (5, 'workshop.owner@example.com', 'Bob', 'Brown', '$2a$12$K8D0WrwLq1WlJETb9XMiget7w/GTgas8aI3gvHGBlrXDAa/rkaxc.', true),
    (6, 'technician1@example.com', 'Charlie', 'Davis', '$2a$12$hZbOqzk9wowrOWjqknKlb.ePragbvkRtbAj17cAjUxDNCmtc.BmCW', true),
    (7, 'technician2@example.com', 'Harry', 'Potter', '$2a$12$hZbOqzk9wowrOWjqknKlb.ePragbvkRtbAj17cAjUxDNCmtc.BmCW', true);

-- Insert into admins
INSERT INTO public.admins (user_id)
VALUES
    (3);

-- Insert into customer
INSERT INTO public.customer (user_id, address, phone)
VALUES
    (4, '123 Main St, Springfield', '555-1234'),
    (1, '123 Neverland', '555-5678');

-- Insert into workshop_owner
INSERT INTO public.workshop_owner (user_id)
VALUES
    (5);

-- Insert into workshop
INSERT INTO public.workshop (owner_user_id, location, name)
VALUES
    (5, '456 Elm St, Springfield', 'Bob''s Bike Workshop'),
    (5, 'Harry Potter lane 123', 'Not Bob''s Bike Workshop');

-- Insert into technician
INSERT INTO public.technician (user_id, training_date, workshop_workshop_id)
VALUES
    (6, '2023-01-15', 1),
    (7, '2023-01-15', 2);

-- Insert into e_bike_model
INSERT INTO public.e_bike_model (battery_capacity, battery_max_support, engine_power_max, engine_power_nominal, mileage, motor_torque, bike_size, brand, gear_type, model, motor_type, power_train, horizontal_inclination_range, vertical_inclination_range)
VALUES ( 5000, 100, 500, 500, 1000, 105, 'Large','Carrera', '10-speed', 'R 1000','Brushless', 'Mid-drive',2.5,5);

INSERT INTO public.e_bike_model (
    battery_capacity, battery_max_support, engine_power_max, engine_power_nominal,
    mileage, motor_torque, bike_size, brand, gear_type, model, motor_type, power_train,
    horizontal_inclination_range, vertical_inclination_range
)
VALUES (
           6000, 120, 750, 700,
           1200, 110, 'Medium', 'Specialized', '12-speed', 'Turbo Vado SL', 'Brushless', 'Rear-hub',
           3.0, 6.0
       );


-- Insert into e_bike
INSERT INTO public.e_bike (chassis_number, registration_date, customer_user_id, ebike_model_ebike_model_id)
VALUES
    (5000,  '2022-05-01', 4, 1);

-- Insert new e_bike for John Doe
INSERT INTO public.e_bike (
    chassis_number, registration_date, customer_user_id, ebike_model_ebike_model_id
)
VALUES (
           5001, '2025-05-25', 1, 2
       );

-- Insert into test_bench
INSERT INTO public.test_bench (bench_status, creation_date, workshop_workshop_id)
VALUES
    (1, '2023-10-01', 1),
    (1, '2023-12-12', 1),
    (1, '2024-12-12', 2);

INSERT INTO public.components (
    tyres, bell, crank, electric_cabling, frame, handles, chain, pedals, reflectors,
    brake_pads, brake_handles, brake_cables, brake_disks, shift_cables, mudguards,
    handlebar, rear_gear, front_gear, spokes, rear_suspension, front_suspension, saddle,
    rear_light, rear_brake, derailleur_gears, display, phone_holder, hub_gear,
    front_light, front_brake, saddle_suspension
) VALUES (
             'GOOD', 'GOOD', 'GOOD', 'GOOD', 'GOOD', 'GOOD', 'GOOD', 'GOOD', 'GOOD',
             'GOOD', 'BAD', 'VERY_BAD', 'VERY_BAD', 'VERY_BAD', 'VERY_GOOD',
             'VERY_GOOD', 'VERY_GOOD', 'VERY_GOOD', 'VERY_GOOD', 'VERY_GOOD', 'VERY_GOOD',
             'GOOD', 'BAD', 'BAD', 'GOOD', 'GOOD', 'GOOD',
             'GOOD', 'GOOD', 'NA','GOOD'
         );

INSERT INTO public.test (date, pre_test, e_bike_ebike_id, technician_user_id, test_bench_serial_number, test_id, status, components_id)
VALUES ('2025-03-31', true, 1, 6, 1, 1, 'COMPLETED',1);


INSERT INTO public.test_report (date, pre_test, report_id, test_test_id, comments, generated_id, type)
VALUES ('2025-03-31', true, 1, 1, null, '2ba31bce-7fc1-45e0-a822-ad7c95f6fb4a', 'FAST');


INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.304214, 19, 53, 41, 22.27482, 81, 0, 400, 1478, 50.31403, 125, 37, 2707.531, 100, false, 1.6181464, -8.70411, 200, 1, 1, '2025-03-31T14:36:44.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.304214, 18, 60, 3, 23.10355, 75, 0, 400, 1165, 50.59999, 125, 37, 3899.5298, 100, false, 1.0213547, -6.161338, 200, 2, 1, '2025-03-31T14:36:44.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.304214, 12, 69, 29, 20.430721, 72, 0, 400, 1188, 50.912605, 125, 37, 3551.9631, 100, false, 1.0264678, -2.032753, 200, 3, 1, '2025-03-31T14:36:44.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.295334, 20, 56, 6, 23.3097, 93, 0, 400, 1278, 50.949963, 125, 37, 3894.136, 100, false, 1.0732825, -6.9475675, 200, 4, 1, '2025-03-31T14:36:45.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.287285, 18, 65, 41, 24.145256, 76, 0, 400, 1110, 50.37097, 125, 37, 3236.4956, 100, false, 1.8359799, 1.5305147, 200, 5, 1, '2025-03-31T14:36:45.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.28443, 16, 71, 31, 23.991264, 69, 0, 400, 1332, 50.22504, 125, 37, 3793.3574, 100, false, 1.7628636, -4.8135304, 200, 6, 1, '2025-03-31T14:36:45.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.27721, 18, 65, 8, 22.201319, 87, 0, 400, 1131, 50.819057, 125, 37, 2273.5515, 100, false, 1.6712916, 7.03932, 200, 7, 1, '2025-03-31T14:36:46.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.2768, 15, 67, 6, 23.635447, 94, 0, 400, 1330, 50.60952, 125, 37, 3303.1523, 100, false, 1.7281933, 6.0314846, 200, 8, 1, '2025-03-31T14:36:46.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.26794, 18, 70, 34, 21.890205, 81, 0, 400, 1316, 50.477676, 125, 37, 2763.567, 100, false, 1.9094954, -4.983882, 200, 9, 1, '2025-03-31T14:36:46.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.265305, 18, 69, 1, 20.361773, 79, 0, 400, 1338, 50.972824, 125, 37, 3177.064, 100, false, 1.0347021, -9.217448, 200, 10, 1, '2025-03-31T14:36:47.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.265305, 16, 73, 25, 23.848722, 69, 0, 400, 1007, 50.582596, 125, 37, 3954.8943, 100, false, 1.5639107, -8.252146, 200, 11, 1, '2025-03-31T14:36:47.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.265305, 12, 56, 26, 24.92499, 72, 0, 400, 1045, 50.348316, 125, 37, 3388.5513, 100, false, 1.1324253, -8.889585, 200, 12, 1, '2025-03-31T14:36:47.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.2638, 12, 69, 16, 21.177292, 57, 0, 400, 1467, 50.47556, 125, 37, 3949.5854, 100, false, 1.6441042, 0.9561901, 200, 13, 1, '2025-03-31T14:36:48.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.262825, 17, 59, 40, 21.272432, 88, 0, 400, 1243, 50.62009, 125, 37, 3656.9224, 100, false, 1.299912, 9.260569, 200, 14, 1, '2025-03-31T14:36:48.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.262825, 12, 75, 23, 22.609428, 61, 0, 400, 1344, 50.202908, 125, 37, 3810.5884, 100, false, 1.3846469, 1.4267864, 200, 15, 1, '2025-03-31T14:36:48.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.25561, 20, 54, 17, 20.070906, 65, 0, 400, 1436, 50.802254, 125, 37, 2723.8333, 100, false, 1.098597, -9.564348, 200, 16, 1, '2025-03-31T14:36:49.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.25561, 19, 53, 2, 23.328964, 68, 0, 400, 1466, 50.93246, 125, 37, 3766.4734, 100, false, 1.7786363, -7.741716, 200, 17, 1, '2025-03-31T14:36:49.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.25561, 18, 68, 29, 21.210024, 55, 0, 400, 1072, 50.02327, 125, 37, 2224.571, 100, false, 1.3465307, -6.299673, 200, 18, 1, '2025-03-31T14:36:49.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.25561, 13, 53, 31, 22.525717, 60, 0, 400, 1282, 50.83166, 125, 37, 2762.88, 100, false, 1.0506775, 8.318665, 200, 19, 1, '2025-03-31T14:36:50.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.25561, 15, 68, 12, 22.329113, 93, 0, 400, 1312, 50.983105, 125, 37, 3945.5142, 100, false, 1.7765313, -6.542658, 200, 20, 1, '2025-03-31T14:36:50.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.24814, 15, 50, 31, 23.335752, 83, 0, 400, 1383, 50.50692, 125, 37, 3615.9238, 100, false, 1.1258309, -1.5553617, 200, 21, 1, '2025-03-31T14:36:50.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.24281, 13, 69, 12, 22.906519, 66, 0, 400, 1035, 50.551517, 125, 37, 3777.9646, 100, false, 1.3955754, -1.1852703, 200, 22, 1, '2025-03-31T14:36:51.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.24281, 17, 57, 30, 24.210802, 87, 0, 400, 1087, 50.612473, 125, 37, 2007.5997, 100, false, 1.9397793, 0.20409489, 200, 23, 1, '2025-03-31T14:36:51.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.24281, 14, 55, 6, 20.44205, 68, 0, 400, 1260, 50.318325, 125, 37, 2950.3984, 100, false, 1.6657835, 3.3555498, 200, 24, 1, '2025-03-31T14:36:51.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.23604, 13, 69, 24, 21.318453, 82, 0, 400, 1428, 50.46652, 125, 37, 2580.5225, 100, false, 1.5796041, -5.510372, 200, 25, 1, '2025-03-31T14:36:52.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.23604, 16, 68, 1, 23.366756, 68, 0, 400, 1211, 50.3956, 125, 37, 3017.4163, 100, false, 1.0822546, 9.035532, 200, 26, 1, '2025-03-31T14:36:52.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.230034, 18, 60, 13, 20.617096, 71, 0, 400, 1480, 50.03528, 125, 37, 3246.8113, 100, false, 1.5289342, 5.736766, 200, 27, 1, '2025-03-31T14:36:52.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.22748, 16, 51, 12, 23.048826, 96, 0, 400, 1443, 50.63485, 125, 37, 3388.9446, 100, false, 1.5492916, 4.1165676, 200, 28, 1, '2025-03-31T14:36:53.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.22725, 14, 63, 13, 24.333221, 66, 0, 400, 1358, 50.163437, 125, 37, 2043.4961, 100, false, 1.0482935, -0.3180971, 200, 29, 1, '2025-03-31T14:36:53.197');
INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temperature_celsius, battery_voltage, bike_wheel_speed_kmh, cadence_rpm, charge_status, engine_power_watt, engine_rpm, horizontal_inclination, load_celln, load_power, rol_hz, roll_torque, status_plug, torque_crank_nm, vertical_inclination, wheel_power_watt, bike_evaluationid, test_report_report_id, time_stamp) VALUES (4, 86.225334, 17, 68, 34, 22.168285, 75, 0, 400, 1470, 50.576134, 125, 37, 3426.2922, 100, false, 1.45481, 4.9968824, 200, 30, 1, '2025-03-31T14:36:53.197');

SELECT setval('users_user_id_seq', (SELECT MAX(user_id) FROM users) + 1);
SELECT setval('test_test_id_seq', (SELECT MAX(test_id) FROM test) + 1);
SELECT setval('test_report_report_id_seq', (SELECT MAX(report_id) FROM test_report) + 1);
SELECT setval('bike_evaluation_bike_evaluationid_seq', (SELECT MAX(bike_evaluationid) FROM bike_evaluation) + 1);

