-- INSERT INTO admins (first_name, last_name, email, password)
-- VALUES ('Paco', 'Admin', 'paco@example.com', 'securepassword');
-- 
-- INSERT INTO workshop_owner(email, first_name, last_name, password)
-- VALUES ('manolo@fiets.com', 'Manolo', 'Souza', 'manolo1234');
-- 


INSERT INTO public.admins (user_id, email, first_name, last_name, password) VALUES
                                                                                (1, 'admin1@example.com', 'John', 'Doe', 'admin123'),
                                                                                (2, 'admin2@example.com', 'Jane', 'Smith', 'admin456');

INSERT INTO public.customer (user_id, address, email, first_name, last_name, password, phone) VALUES
                                                                                                  (1, '123 Main St, Springfield', 'customer1@example.com', 'Alice', 'Brown', 'customer123', '555-1234'),
                                                                                                  (2, '456 Elm St, Shelbyville', 'customer2@example.com', 'Bob', 'Davis', 'customer456', '555-5678'),
                                                                                                  (3, '789 Oak St, Capital City', 'customer3@example.com', 'Charlie', 'Evans', 'customer789', '555-9101');


INSERT INTO public.workshop_owner (user_id, email, first_name, last_name, password) VALUES
                                                                                        (1, 'owner1@example.com', 'Mike', 'Johnson', 'owner123'),
                                                                                        (2, 'owner2@example.com', 'Sarah', 'Wilson', 'owner456');

INSERT INTO public.workshop (owner_user_id, location, name) VALUES
                                                                (1, '123 Workshop St, Springfield', 'Springfield Bike Workshop'),
                                                                (2, '456 Repair St, Shelbyville', 'Shelbyville Bike Repair');


INSERT INTO public.technician (training_date, user_id, workshop_workshop_id, email, first_name, last_name, password) VALUES
                                                                                                                         ('2023-01-15', 1, 1, 'tech1@example.com', 'Tom', 'Harris', 'tech123'),
                                                                                                                         ('2023-02-20', 2, 2, 'tech2@example.com', 'Emily', 'Clark', 'tech456');


INSERT INTO public.e_bike (battery_capacity, battery_max_support, engine_power_max, engine_power_nominal, mileage, motor_torque, production_date, customer_user_id, bike_size, chassis_number, gear, motor_type, power_train) VALUES
                                                                                                                                                                                                                                  (500, 1000, 750, 500, 1500, 50, '2022-05-01', 1, 'M', 'CH123456', '10-speed', 'Brushless', 'Mid-drive'),
                                                                                                                                                                                                                                  (600, 1200, 800, 600, 2000, 60, '2021-08-15', 2, 'L', 'CH654321', '11-speed', 'Brushed', 'Hub-drive'),
                                                                                                                                                                                                                                  (550, 1100, 700, 550, 1800, 55, '2023-03-10', 3, 'S', 'CH789012', '9-speed', 'Brushless', 'Mid-drive');

INSERT INTO public.test_bench (bench_status, workshop_id) VALUES
                                                              (1, 1),
                                                              (0, 2),
                                                              (2, 1);

INSERT INTO public.bike_evaluation (assistance_level, battery_capacity, battery_current, battery_temp, battery_voltage, cadence, charge_status, engine, engine_power, horizontal_inclination, load_cell, load_power, roll, roll_torque, status_plug, torque_crank, vertical_inclination, wheel_power, wheel_speed, bike_evaluationid, date_time, test_report_report_id) VALUES
                                                                                                                                                                                                                                                                                                                                                                            (3, 500.0, 2.5, 25.0, 48.0, 80.0, 1, 1, 500.0, 5.0, 10.0, 250, 0.5, 15.0, TRUE, 30, 2.0, 400.0, 25.0, 1, '2023-10-01 10:00:00', NULL),
                                                                                                                                                                                                                                                                                                                                                                            (2, 600.0, 3.0, 30.0, 52.0, 85.0, 2, 1, 600.0, 6.0, 12.0, 300, 0.6, 18.0, FALSE, 35, 3.0, 450.0, 30.0, 2, '2023-10-02 11:00:00', NULL),
                                                                                                                                                                                                                                                                                                                                                                            (4, 550.0, 2.8, 28.0, 50.0, 82.0, 1, 1, 550.0, 5.5, 11.0, 275, 0.55, 16.5, TRUE, 32, 2.5, 425.0, 27.5, 3, '2023-10-03 12:00:00', NULL);

INSERT INTO public.test_report (date, pre_test, total_score, bike_evaluation_bike_evaluationid, bike_evaluation_date_time, ebike_ebike_id, technician_user_id, test_bench_serial_number, work_shop_workshop_id, comments) VALUES
                                                                                                                                                                                                                              ('2023-10-01', TRUE, 95, 1, '2023-10-01 10:00:00', 1, 1, 1, 1, 'Excellent condition, no issues found.'),
                                                                                                                                                                                                                              ('2023-10-02', FALSE, 85, 2, '2023-10-02 11:00:00', 2, 2, 2, 2, 'Minor issues detected, needs tuning.'),
                                                                                                                                                                                                                              ('2023-10-03', TRUE, 90, 3, '2023-10-03 12:00:00', 3, 1, 3, 1, 'Good condition, slight adjustments needed.');

UPDATE public.bike_evaluation SET test_report_report_id = 1 WHERE bike_evaluationid = 1 AND date_time = '2023-10-01 10:00:00';
UPDATE public.bike_evaluation SET test_report_report_id = 2 WHERE bike_evaluationid = 2 AND date_time = '2023-10-02 11:00:00';
UPDATE public.bike_evaluation SET test_report_report_id = 3 WHERE bike_evaluationid = 3 AND date_time = '2023-10-03 12:00:00';