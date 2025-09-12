CREATE TABLE organizer (
	id bigserial NOT NULL,
	created timestamp NULL,
	"name" varchar(255) NULL,
	CONSTRAINT organizer_pkey PRIMARY KEY (id)
);

CREATE TABLE venue (
	id bigserial NOT NULL,
	created timestamp NULL,
	city varchar(255) NULL,
	country varchar(255) NULL,
	"name" varchar(255) NULL,
	postal_code varchar(255) NULL,
	state varchar(255) NULL,
	street_address varchar(255) NULL,
	street_address2 varchar(255) NULL,
	CONSTRAINT venue_pkey PRIMARY KEY (id)
);

CREATE TABLE "event" (
	id bigserial NOT NULL,
	created timestamp NULL,
	description varchar(255) NULL,
	end_time timestamp NULL,
	"name" varchar(255) NULL,
	start_time timestamp NULL,
	started bool NULL,
	zone_id bytea NULL,
	organizer_id int8 NOT NULL,
	venue_id int8 NULL,
	CONSTRAINT event_pkey PRIMARY KEY (id),
	CONSTRAINT fkik6obgrxb8c6aakhf8fj7gs9h FOREIGN KEY (organizer_id) REFERENCES organizer(id),
	CONSTRAINT fkthgbmd6s6hp4l47kx1sh4cf9n FOREIGN KEY (venue_id) REFERENCES venue(id)
);


CREATE TABLE participant (
	id bigserial NOT NULL,
	created timestamp NULL,
	checked_in bool NULL,
	email varchar(255) NOT NULL,
	"name" varchar(255) NOT NULL,
	event_id int8 NOT NULL,
	CONSTRAINT participant_pkey PRIMARY KEY (id),
	CONSTRAINT fkojeqkvv72xcx0ytdqkik7objq FOREIGN KEY (event_id) REFERENCES "event"(id)
);
