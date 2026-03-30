INSERT INTO venues (venue_name, location) VALUES
                                              ('Grand Hall', 'New York'),
                                              ('Sunset Arena', 'Los Angeles'),
                                              ('Riverfront Center', 'Chicago'),
                                              ('Skyline Pavilion', 'Houston'),
                                              ('Oceanview Theater', 'Miami'),
                                              ('Mountain Lodge', 'Denver'),
                                              ('Capitol Auditorium', 'Washington DC'),
                                              ('Harbor Convention Center', 'Seattle');


INSERT INTO events (event_name, event_date, venue_id) VALUES
                                                          ('Tech Conference 2026', '2026-05-10 09:00:00', 27),
                                                          ('Music Festival', '2026-06-15 18:00:00', 28),
                                                          ('Art Expo', '2026-07-20 10:00:00', 31),
                                                          ('Business Summit', '2026-08-05 09:30:00', 29),
                                                          ('Film Premiere', '2026-09-12 20:00:00', 28),
                                                          ('Food Fair', '2026-10-01 11:00:00', 27),
                                                          ('Political Forum', '2026-11-03 14:00:00', 29),
                                                          ('Gaming Convention', '2026-12-08 12:00:00', 28);


-- Attendees
INSERT INTO attendees (attendee_name, email) VALUES
                                                 ('Alice Johnson', 'alice.johnson@example.com'),
                                                 ('Bob Smith', 'bob.smith@example.com'),
                                                 ('Charlie Davis', 'charlie.davis@example.com'),
                                                 ('Diana Lee', 'diana.lee@example.com'),
                                                 ('Ethan Brown', 'ethan.brown@example.com'),
                                                 ('Fiona Clark', 'fiona.clark@example.com');
