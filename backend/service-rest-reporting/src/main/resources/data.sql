-- Tunisian Incident Test Data
-- Service B: Citizen Reporting System

-- Tunis Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        district,
        status,
        reporter_name,
        reporter_phone,
        reporter_email,
        priority
    )
VALUES (
        'POTHOLE',
        'Dangerous pothole on Avenue Habib Bourguiba causing traffic issues',
        36.8065,
        10.1815,
        'Avenue Habib Bourguiba',
        'TUNIS',
        'Tunis',
        'Centre Ville',
        'REPORTED',
        'Ahmed Ben Salah',
        '+216 20 123 456',
        'ahmed.bensalah@email.tn',
        'HIGH'
    ),
    (
        'STREET_LIGHTING',
        'Broken street light on Rue de la Liberté',
        36.8125,
        10.1789,
        'Rue de la Liberté',
        'TUNIS',
        'Tunis',
        'Lafayette',
        'REPORTED',
        'Fatma Trabelsi',
        '+216 22 987 654',
        'fatma.trabelsi@email.tn',
        'MEDIUM'
    ),
    (
        'WATER_LEAK',
        'Major water leak on Avenue Mohamed V',
        36.8089,
        10.1856,
        'Avenue Mohamed V',
        'TUNIS',
        'Tunis',
        'Médina',
        'IN_PROGRESS',
        'Mohamed Gharbi',
        '+216 98 456 123',
        'mohamed.gharbi@email.tn',
        'URGENT'
    );

-- Sfax Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        reporter_email,
        priority
    )
VALUES (
        'GARBAGE_COLLECTION',
        'Garbage not collected for 3 days',
        34.7406,
        10.7603,
        'Avenue Majida Boulila',
        'SFAX',
        'Sfax',
        'REPORTED',
        'Salma Hamdi',
        '+216 25 789 012',
        'salma.hamdi@email.tn',
        'HIGH'
    ),
    (
        'ILLEGAL_DUMPING',
        'Illegal dump site near central market',
        34.7450,
        10.7650,
        'Marché Central Sfax',
        'SFAX',
        'Sfax',
        'REPORTED',
        'Karim Jebali',
        '+216 29 345 678',
        'karim.jebali@email.tn',
        'MEDIUM'
    ),
    (
        'POLLUTION',
        'Industrial pollution affecting residential area',
        34.7500,
        10.7700,
        'Zone Industrielle',
        'SFAX',
        'Sfax',
        'IN_PROGRESS',
        'Nour Mansour',
        '+216 21 567 890',
        'nour.mansour@email.tn',
        'HIGH'
    );

-- Sousse Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        reporter_email,
        priority
    )
VALUES (
        'ACCIDENT',
        'Traffic accident at intersection',
        35.8256,
        10.6369,
        'Boulevard 14 Janvier',
        'SOUSSE',
        'Sousse',
        'RESOLVED',
        'Nadia Mansour',
        '+216 21 234 567',
        'nadia.mansour@email.tn',
        'URGENT'
    ),
    (
        'FIRE',
        'Small fire in commercial building',
        35.8289,
        10.6412,
        'Rue de Paris',
        'SOUSSE',
        'Sousse',
        'IN_PROGRESS',
        'Hichem Bouazizi',
        '+216 55 678 901',
        'hichem.bouazizi@email.tn',
        'URGENT'
    );

-- Bizerte Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        priority
    )
VALUES (
        'FLOOD',
        'Flooding after heavy rain',
        37.2746,
        9.8739,
        'Avenue de la République',
        'BIZERTE',
        'Bizerte',
        'REPORTED',
        'Leila Brahim',
        '+216 24 567 890',
        'HIGH'
    ),
    (
        'TREE_FALLEN',
        'Fallen tree blocking road',
        37.2800,
        9.8800,
        'Route de Tunis',
        'BIZERTE',
        'Bizerte',
        'IN_PROGRESS',
        'Youssef Khelifi',
        '+216 26 890 123',
        'MEDIUM'
    );

-- Kairouan Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        priority
    )
VALUES (
        'VANDALISM',
        'Graffiti on historical monument',
        35.6781,
        10.0963,
        'Grande Mosquée de Kairouan',
        'KAIROUAN',
        'Kairouan',
        'REPORTED',
        'Amira Sassi',
        '+216 23 456 789',
        'HIGH'
    ),
    (
        'SEWAGE_ISSUE',
        'Sewage problem in residential area',
        35.6850,
        10.1000,
        'Quartier El Faouz',
        'KAIROUAN',
        'Kairouan',
        'REPORTED',
        'Riadh Mejri',
        '+216 27 123 456',
        'URGENT'
    );

-- Ariana Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        priority
    )
VALUES (
        'NOISE_COMPLAINT',
        'Excessive noise from construction site',
        36.8625,
        10.1956,
        'Cité Ennasr',
        'ARIANA',
        'Ariana',
        'REPORTED',
        'Sami Bouaziz',
        '+216 22 111 222',
        'LOW'
    ),
    (
        'STRAY_ANIMALS',
        'Stray dogs in residential neighborhood',
        36.8700,
        10.2000,
        'Raoued',
        'ARIANA',
        'Ariana',
        'REPORTED',
        'Ines Gharbi',
        '+216 25 333 444',
        'MEDIUM'
    );

-- Monastir Governorate
INSERT INTO
    incidents (
        type,
        description,
        latitude,
        longitude,
        address,
        governorate,
        city,
        status,
        reporter_name,
        reporter_phone,
        priority
    )
VALUES (
        'POTHOLE',
        'Multiple potholes on coastal road',
        35.7774,
        10.8263,
        'Route de la Corniche',
        'MONASTIR',
        'Monastir',
        'REPORTED',
        'Tarek Hamdi',
        '+216 28 555 666',
        'MEDIUM'
    );