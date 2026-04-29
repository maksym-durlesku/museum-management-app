
-- password 12345
INSERT INTO application_users (id, name, email, password, role)
VALUES (1, 'Maksym Durlesku', 'max@gmail.com', '$2a$10$uvV5oXks0aAm2dSIAwMwXO28qSsJaZoWf58A9cmWHvM2CtuDLpgCi', 'ADMIN');

-- password 123321
INSERT INTO application_users (id, name, email, password, role)
VALUES (2, 'Anna Smith', 'anna@gmail.com', '$2a$10$3SSGyb.o5xTNWPVapuRsP.kdGZ6gN5NByMAyzR42oxfQ.hr69rUia', 'USER');

-- password 1234554321
INSERT INTO application_users (id, name, email, password, role)
VALUES (3, 'John Brown', 'john@gmail.com', '$2a$10$ge.jdrFvGB8qTxCEob0nxe83I570UKi8R.GcHQgw9/.txIXcnSf/C', 'USER');

ALTER TABLE APPLICATION_USERS ALTER COLUMN id RESTART WITH 4;


INSERT INTO museum (museum_id, name, location, established_date, visitor_capacity, rating, image_url, is_public, type, image_file_name,owner_id)
VALUES
    (1, 'State Hermitage Museum', 'St. Petersburg, Russia', '1764-12-07', 5000, 4.8, 'hermitage.jpg', TRUE, 'ART', 'hermitage.jpg', 1),
    (2, 'Louvre Museum', 'Paris, France', '1793-08-10', 9000, 4.7, 'louvre.jpg', TRUE, 'ART', 'louvre.jpg', 2),
    (3, 'Metropolitan Museum of Art', 'New York, USA', '1872-04-13', 6500, 4.6, 'met.jpg', TRUE, 'ART', 'met.jpg', 3),
    (4, 'British Museum', 'London, UK', '1753-01-15', 8000, 4.5, 'british.jpg', TRUE, 'HISTORY', 'british.jpg', 1),
    (5, 'Smithsonian National Museum of Natural History', 'Washington D.C., USA', '1910-06-11', 7500, 4.4, 'smithsonian.jpg', TRUE, 'SCIENCE', 'smithsonian.jpg', 2),

    (6, 'Museo del Prado', 'Madrid, Spain', '1819-11-19', 7000, 4.7, 'prado.jpg', TRUE, 'ART', 'prado.jpg', 3),
    (7, 'Uffizi Gallery', 'Florence, Italy', '1581-01-01', 4000, 4.6, 'uffizi.jpg', TRUE, 'ART', 'uffizi.jpg', 1),
    (8, 'Tate Modern', 'London, UK', '2000-05-12', 6000, 4.5, 'tate.jpg', TRUE, 'ART', 'tate.jpg', 2),
    (9, 'Rijksmuseum', 'Amsterdam, Netherlands', '1800-05-31', 5500, 4.6, 'rijks.jpg', TRUE, 'ART', 'rijks.jpg', 3),
    (10, 'Van Gogh Museum', 'Amsterdam, Netherlands', '1973-06-02', 3000, 4.7, 'vangogh.jpg', TRUE, 'ART', 'vangogh.jpg', 1),

    (11, 'National Gallery of Art', 'Washington D.C., USA', '1937-03-17', 4500, 4.4, 'nga.jpg', TRUE, 'ART', 'nga.jpg', 2),
    (12, 'Musee d Orsay', 'Paris, France', '1986-12-09', 3500, 4.6, 'orsay.jpg', TRUE, 'ART', 'orsay.jpg', 3),
    (13, 'Kunsthistorisches Museum', 'Vienna, Austria', '1891-10-17', 4200, 4.5, 'khm.jpg', TRUE, 'ART', 'khm.jpg', 1),

    (14, 'National Museum of China', 'Beijing, China', '1959-10-01', 10000, 4.4, 'china.jpg', TRUE, 'HISTORY', 'china.jpg', 2),
    (15, 'Acropolis Museum', 'Athens, Greece', '2009-06-20', 3500, 4.7, 'acropolis.jpg', TRUE, 'HISTORY', 'acropolis.jpg', 3),
    (16, 'Pergamon Museum', 'Berlin, Germany', '1930-10-18', 6000, 4.6, 'pergamon.jpg', TRUE, 'HISTORY', 'pergamon.jpg', 1),
    (17, 'National WWII Museum', 'New Orleans, USA', '2000-06-06', 3800, 4.8, 'ww2.jpg', TRUE, 'HISTORY', 'ww2.jpg', 2),
    (18, 'Topkapi Palace Museum', 'Istanbul, Turkey', '1924-04-03', 4500, 4.6, 'topkapi.jpg', TRUE, 'HISTORY', 'topkapi.jpg', 3),
    (19, 'Egyptian Museum', 'Cairo, Egypt', '1902-11-15', 5000, 4.5, 'egypt.jpg', TRUE, 'HISTORY', 'egypt.jpg', 1),
    (20, 'Warsaw Uprising Museum', 'Warsaw, Poland', '2004-07-31', 3000, 4.7, 'warsaw.jpg', TRUE, 'HISTORY', 'warsaw.jpg', 2),
    (21, 'Vatican Museums', 'Vatican City', '1506-01-01', 12000, 4.8, 'vatican.jpg', TRUE, 'HISTORY', 'vatican.jpg', 3),

    (22, 'Deutsches Museum', 'Munich, Germany', '1903-06-28', 9000, 4.6, 'deutsches.jpg', TRUE, 'SCIENCE', 'deutsches.jpg', 1),
    (23, 'Science Museum London', 'London, UK', '1857-12-12', 8500, 4.5, 'science_london.jpg', TRUE, 'SCIENCE', 'science_london.jpg', 2),
    (24, 'Exploratorium', 'San Francisco, USA', '1969-09-01', 4000, 4.6, 'explora.jpg', TRUE, 'SCIENCE', 'explora.jpg', 3),
    (25, 'Museum of Science and Industry', 'Chicago, USA', '1933-07-01', 7500, 4.5, 'msi.jpg', TRUE, 'SCIENCE', 'msi.jpg', 1),
    (26, 'Cité des Sciences et de l Industrie', 'Paris, France', '1986-03-13', 9000, 4.4, 'cite.jpg', TRUE, 'SCIENCE', 'cite.jpg', 2),
    (27, 'Ontario Science Centre', 'Toronto, Canada', '1969-09-26', 5000, 4.3, 'ontario.jpg', TRUE, 'SCIENCE', 'ontario.jpg', 3),
    (28, 'Technorama', 'Winterthur, Switzerland', '1982-05-01', 3500, 4.6, 'technorama.jpg', TRUE, 'SCIENCE', 'technorama.jpg', 1),

    (29, 'Computer History Museum', 'Mountain View, USA', '1996-01-01', 3000, 4.7, 'chm.jpg', TRUE, 'TECHNOLOGY', 'chm.jpg', 2),
    (30, 'Museum of Science and Technology', 'Ottawa, Canada', '1967-11-01', 4500, 4.5, 'ottawa_tech.jpg', TRUE, 'TECHNOLOGY', 'ottawa_tech.jpg', 3),
    (31, 'Tech Museum of Innovation', 'San Jose, USA', '1998-10-31', 5000, 4.4, 'techmuseum.jpg', TRUE, 'TECHNOLOGY', 'techmuseum.jpg', 1),
    (32, 'Ars Electronica Center', 'Linz, Austria', '1996-09-02', 2500, 4.6, 'aec.jpg', TRUE, 'TECHNOLOGY', 'aec.jpg', 2),

    (33, 'Museum of Ice Cream', 'New York, USA', '2016-07-01', 1500, 4.2, 'icecream.jpg', TRUE, 'OTHER', 'icecream.jpg', 3),
    (34, 'Guinness World Records Museum', 'Copenhagen, Denmark', '1985-01-01', 2000, 3.9, 'guinness.jpg', TRUE, 'OTHER', 'guinness.jpg', 1),
    (35, 'House of Music', 'Vienna, Austria', '2000-06-15', 1800, 4.3, 'housemusic.jpg', TRUE, 'OTHER', 'housemusic.jpg', 2);


INSERT INTO exhibit (exhibit_id, title, description, creation_date, number_of_items, estimated_value, image_url, is_on_display, category, image_file_name)
VALUES
    (1, 'Mona Lisa', 'Leonardo da Vinci''s masterpiece portrait', '1503-01-01', 1, 850000000.0, 'mona-lisa.jpg', TRUE, 'PAINTING', 'mona-lisa.jpg'),
    (2, 'Impressionist Masters', 'Collection of French Impressionist paintings', '1874-01-01', 45, 120000000.0, 'impressionist.jpg', TRUE, 'PAINTING', 'impressionist.jpg'),
    (3, 'Ancient Egyptian Artifacts', 'Treasures from ancient Egypt including mummies and sarcophagi', '2000-01-01', 234, 95000000.0, 'egyptian.jpg', TRUE, 'ARTIFACT', 'egyptian.jpg'),
    (4, 'Renaissance Sculptures', 'Marble sculptures from Italian Renaissance masters', '1400-01-01', 18, 75000000.0, 'renaissance.jpg', TRUE, 'SCULPTURE', 'renaissance.jpg'),
    (5, 'Hope Diamond and Precious Gems', 'World''s most famous diamonds and precious stones', '1600-01-01', 156, 200000000.0, 'diamonds.jpg', TRUE, 'ARTIFACT', 'diamonds.jpg'),
    (6, 'Modern Art Revolution', '20th century avant-garde paintings and sculptures', '1900-01-01', 67, 180000000.0, 'modern.jpg', FALSE, 'PAINTING', 'modern.jpg'),

    (7, 'Starry Night', 'Masterpiece by Vincent van Gogh', '1889-06-01', 1, 95000000.0, 'starry-night.jpg', TRUE, 'PAINTING', 'starry-night.jpg'),
    (8, 'The Scream', 'Expressionist work by Edvard Munch', '1893-01-01', 1, 120000000.0, 'scream.jpg', TRUE, 'PAINTING', 'scream.jpg'),
    (9, 'Cubist Innovations', 'Pioneering cubist movement pieces', '1910-01-01', 30, 85000000.0, 'cubism.jpg', TRUE, 'PAINTING', 'cubism.jpg'),
    (10, 'Romantic Landscapes', 'Collection of romantic-era landscapes', '1800-01-01', 22, 45000000.0, 'romantic.jpg', TRUE, 'PAINTING', 'romantic.jpg'),
    (11, 'Futurism Energy', 'Italian futurist artworks', '1912-01-01', 15, 40000000.0, 'futurism.jpg', FALSE, 'PAINTING', 'futurism.jpg'),
    (12, 'Baroque Wonders', 'European baroque art', '1650-01-01', 25, 70000000.0, 'baroque.jpg', FALSE, 'PAINTING', 'baroque.jpg'),
    (13, 'Renaissance Portraits', 'Renaissance portrait gallery', '1500-01-01', 12, 60000000.0, 'renaissance-paintings.jpg', TRUE, 'PAINTING', 'renaissance-paintings.jpg'),

    (14, 'Greek Marble Gods', 'Ancient Greek marble statues', '0500-01-01', 20, 95000000.0, 'greek-gods.jpg', TRUE, 'SCULPTURE', 'greek-gods.jpg'),
    (15, 'Roman Emperor Busts', 'Busts of Roman emperors', '0001-01-01', 30, 60000000.0, 'roman-busts.jpg', TRUE, 'SCULPTURE', 'roman-busts.jpg'),
    (16, 'African Tribal Woodwork', 'Hand-carved African tribal sculptures', '1800-01-01', 50, 30000000.0, 'tribal.jpg', FALSE, 'SCULPTURE', 'tribal.jpg'),
    (17, 'Bronze Asian Figures', 'Ancient and medieval bronze figures', '1200-01-01', 12, 40000000.0, 'bronze.jpg', TRUE, 'SCULPTURE', 'bronze.jpg'),
    (18, 'Neoclassical Marble', 'European neoclassical artworks', '1790-01-01', 10, 55000000.0, 'neoclassical.jpg', TRUE, 'SCULPTURE', 'neoclassical.jpg'),
    (19, 'Abstract Steel Forms', 'Modern abstract steel sculptures', '2000-01-01', 8, 25000000.0, 'steel.jpg', FALSE, 'SCULPTURE', 'steel.jpg'),

    (20, 'Viking Relics', 'Weapons and tools from Viking history', '800-01-01', 70, 55000000.0, 'viking.jpg', TRUE, 'ARTIFACT', 'viking.jpg'),
    (21, 'Samurai Artifacts', 'Weapons and armor from feudal Japan', '1500-01-01', 35, 65000000.0, 'samurai.jpg', TRUE, 'ARTIFACT', 'samurai.jpg'),
    (22, 'Aztec Ritual Items', 'Artifacts used in Aztec rituals', '1400-01-01', 40, 45000000.0, 'aztec.jpg', TRUE, 'ARTIFACT', 'aztec.jpg'),
    (23, 'Medieval Armor', 'Full suits of European medieval armor', '1300-01-01', 20, 85000000.0, 'armor.jpg', FALSE, 'ARTIFACT', 'armor.jpg'),
    (24, 'Chinese Ancient Pottery', 'Historic pottery from Chinese dynasties', '500-01-01', 60, 40000000.0, 'pottery.jpg', FALSE, 'ARTIFACT', 'pottery.jpg'),
    (25, 'Mesopotamian Tablets', 'Clay tablets with ancient writing', '2000-01-01', 15, 75000000.0, 'tablets.jpg', TRUE, 'ARTIFACT', 'tablets.jpg'),

    (26, 'Magna Carta Copy', 'Historic medieval charter', '1215-06-15', 1, 35000000.0, 'magna-carta.jpg', TRUE, 'DOCUMENT', 'magna-carta.jpg'),
    (27, 'Da Vinci Manuscripts', 'Scientific sketches by da Vinci', '1500-01-01', 3, 85000000.0, 'davinci.jpg', FALSE, 'DOCUMENT', 'davinci.jpg'),
    (28, 'Shakespeare First Folio', 'Rare first edition of Shakespeare''s works', '1623-01-01', 1, 75000000.0, 'folio.jpg', TRUE, 'DOCUMENT', 'folio.jpg'),
    (29, 'Ancient Maps Collection', 'Cartographic treasures from centuries past', '1500-01-01', 12, 50000000.0, 'maps.jpg', TRUE, 'DOCUMENT', 'maps.jpg'),
    (30, 'Medieval Manuscripts', 'Illuminated medieval texts', '1300-01-01', 15, 65000000.0, 'manuscripts.jpg', TRUE, 'DOCUMENT', 'manuscripts.jpg'),
    (31, 'Historical Letters', 'Letters written by major historical figures', '1700-01-01', 50, 25000000.0, 'letters.jpg', FALSE, 'DOCUMENT', 'letters.jpg');


INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (1,2);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (1,3);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (2,1);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (2,2);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (2,3);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (3,4);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (3,3);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (3,2);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (4,1);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (4,2);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (5,4);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (5,5);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (5,3);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (6,3);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (6,1);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (7,10);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (7,9);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (7,2);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (8,8);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (8,6);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (8,12);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (9,8);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (9,3);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (10,11);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (10,6);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (11,7);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (11,8);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (12,6);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (12,13);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (13,7);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (13,1);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (14,15);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (14,4);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (15,16);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (15,4);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (16,16);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (16,20);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (17,14);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (17,18);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (18,13);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (18,11);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (19,8);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (19,31);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (20,20);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (20,4);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (21,14);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (21,18);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (22,4);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (22,16);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (23,20);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (23,17);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (24,14);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (24,19);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (25,19);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (25,16);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (26,4);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (26,11);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (27,7);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (27,2);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (28,4);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (28,20);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (29,14);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (29,21);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (30,21);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (30,4);

INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (31,20);
INSERT INTO exhibit_museum (exhibit_id, museum_id) VALUES (31,14);

INSERT INTO curator (curator_id, full_name, specialization, hire_date, years_experience, salary, profile_image_url, is_certified, museum_id)
VALUES
    (1, 'Anna Petrova', 'European Art', '2012-04-10', 12, 52000, 'curator1.jpg', TRUE, 1),
    (2, 'Jean Dupont', 'Renaissance Art', '2015-05-22', 9, 48000, 'curator2.jpg', TRUE, 2),
    (3, 'Michael Johnson', 'Modern Art', '2018-01-15', 6, 45000, 'curator3.jpg', TRUE, 3),
    (4, 'Laura Smith', 'Ancient Civilizations', '2011-03-12', 13, 51000, 'curator4.jpg', TRUE, 4),
    (5, 'Robert Green', 'Natural History', '2016-07-18', 8, 47000, 'curator5.jpg', TRUE, 5),

    (6, 'Carlos Alvarez', 'Baroque Art', '2014-10-10', 10, 46000, 'curator6.jpg', TRUE, 6),
    (7, 'Giulia Rossi', 'Italian Renaissance', '2010-02-02', 14, 53000, 'curator7.jpg', TRUE, 7),
    (8, 'Emily Turner', 'Modern Installations', '2019-08-08', 5, 42000, 'curator8.jpg', TRUE, 8),
    (9, 'Sven Hendriks', 'Dutch Golden Age', '2017-11-11', 7, 47000, 'curator9.jpg', TRUE, 9),
    (10, 'Lara Müller', 'Post-Impressionism', '2013-06-20', 11, 50000, 'curator10.jpg', TRUE, 10),

    (11, 'Thomas Clark', 'Classical Art', '2020-09-01', 4, 41000, 'curator11.jpg', TRUE, 11),
    (12, 'Claire Martin', 'French Art', '2016-12-15', 8, 46000, 'curator12.jpg', TRUE, 12),
    (13, 'Johann Fischer', 'Historical Collections', '2012-03-05', 12, 52000, 'curator13.jpg', TRUE, 13),

    (14, 'Wang Li', 'Asian History', '2014-04-30', 10, 48000, 'curator14.jpg', TRUE, 14),
    (15, 'Irene Papadopoulos', 'Greek History', '2015-05-18', 9, 47000, 'curator15.jpg', TRUE, 15),
    (16, 'Hans Becker', 'Ancient Civilizations', '2013-02-25', 11, 50000, 'curator16.jpg', TRUE, 16),
    (17, 'Louis Carter', 'Military History', '2018-03-12', 6, 44000, 'curator17.jpg', TRUE, 17),
    (18, 'Mehmet Kaya', 'Ottoman History', '2010-06-22', 14, 54000, 'curator18.jpg', TRUE, 18),
    (19, 'Youssef Hassan', 'Egyptology', '2011-11-11', 13, 53000, 'curator19.jpg', TRUE, 19),
    (20, 'Piotr Nowak', '20th Century Europe', '2017-09-19', 7, 47000, 'curator20.jpg', TRUE, 20),
    (21, 'Vito Bellini', 'Religious Artifacts', '2012-02-02', 12, 52000, 'curator21.jpg', TRUE, 21),

    (22, 'Klara Schmidt', 'Engineering History', '2013-04-04', 11, 50000, 'curator22.jpg', TRUE, 22),
    (23, 'Oliver Brown', 'Physics & Technology', '2016-06-16', 8, 47000, 'curator23.jpg', TRUE, 23),
    (24, 'Jason Lee', 'Interactive Exhibits', '2019-10-10', 5, 42000, 'curator24.jpg', TRUE, 24),
    (25, 'Sarah Adams', 'Industrial History', '2014-12-12', 10, 46000, 'curator25.jpg', TRUE, 25),
    (26, 'François Dubois', 'Scientific Collections', '2015-01-20', 9, 47000, 'curator26.jpg', TRUE, 26),
    (27, 'Emily Wilson', 'Innovation & Design', '2020-02-28', 4, 40000, 'curator27.jpg', TRUE, 27),
    (28, 'Ueli Steiner', 'Hands-on Science', '2011-07-07', 13, 52000, 'curator28.jpg', TRUE, 28),

    (29, 'Hannah Kim', 'Tech History', '2016-03-03', 8, 47000, 'curator29.jpg', TRUE, 29),
    (30, 'Patrick Olsen', 'Engineering & Robotics', '2018-02-14', 6, 44000, 'curator30.jpg', TRUE, 30),
    (31, 'Linda Park', 'Innovation', '2019-05-05', 5, 43000, 'curator31.jpg', TRUE, 31),
    (32, 'Markus Weber', 'Digital Art', '2017-07-07', 7, 45000, 'curator32.jpg', TRUE, 32),

    (33, 'Sophia White', 'Contemporary Installations', '2020-10-01', 4, 40000, 'curator33.jpg', TRUE, 33),
    (34, 'Thomas Jensen', 'Records & Curiosities', '2014-03-14', 10, 46000, 'curator34.jpg', TRUE, 34),
    (35, 'Eva Richter', 'Music History', '2012-09-09', 12, 52000, 'curator35.jpg', TRUE, 35);

ALTER TABLE MUSEUM ALTER COLUMN museum_id RESTART WITH 36;
ALTER TABLE EXHIBIT ALTER COLUMN exhibit_id RESTART WITH 32;
ALTER TABLE CURATOR ALTER COLUMN curator_id RESTART WITH 37;
