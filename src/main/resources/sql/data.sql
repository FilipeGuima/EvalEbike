-- Insert a new user
INSERT INTO public.user_credentials (email, first_name, last_name, password, role)
VALUES ('paco@example.com', 'Paco', 'Admin', 'securepassword', 'ADMIN');


-- Insert into admin table (make sure the `user_credentials_user_id` exists first)
-- Assuming `user_id` is auto-generated in the previous step, you can use a subquery to get it
INSERT INTO public.admin (user_credentials_user_id)
VALUES ((SELECT user_id FROM public.user_credentials WHERE email = 'paco@example.com'));
