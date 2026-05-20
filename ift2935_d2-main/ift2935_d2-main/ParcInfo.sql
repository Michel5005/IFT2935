/* Question 1*/

BEGIN TRANSACTION;

CREATE TABLE installer (
    numins integer NOT NULL,
    nposte character varying(255) NOT NULL,
    nlog character varying(255) NOT NULL,
    dateins timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    delai integer
);

CREATE SEQUENCE installer_numins_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE installer_numins_seq OWNED BY public.installer.numins;

CREATE TABLE logiciel (
    nlog character varying(255) NOT NULL,
    nomlog character varying(255) NOT NULL,
    dateach date,
    version character varying(255) NOT NULL,
    typelog character varying(255) NOT NULL,
    prix real NOT NULL,
    CONSTRAINT logiciel_prix_check CHECK ((prix >= (0)::double precision))
);

CREATE TABLE poste (
    nposte character varying(255) NOT NULL,
    nomposte character varying(255) NOT NULL,
    indip character varying(255) NOT NULL,
    ad character varying(255),
    typeposte character varying(255) NOT NULL,
    nsalle character varying(255) NOT NULL,
    CONSTRAINT poste_ad_check CHECK (((0 <= (ad)::integer) AND ((ad)::integer <= 255)))
);

CREATE TABLE salle (
    nsalle character varying(255) NOT NULL,
    nomsalle character varying(255) NOT NULL,
    nbposte integer NOT NULL,
    indip character varying(255) NOT NULL
);

CREATE TABLE segment (
    indip character varying(255) NOT NULL,
    nomsegment character varying(255) NOT NULL,
    etage integer
);

CREATE TABLE types (
    typelp character varying(255) NOT NULL,
    nomtypes character varying(255) NOT NULL
);

ALTER TABLE ONLY installer ALTER COLUMN numins SET DEFAULT nextval('public.installer_numins_seq'::regclass);

ALTER TABLE ONLY installer
    ADD CONSTRAINT installer_pkey PRIMARY KEY (numins);

ALTER TABLE ONLY logiciel
    ADD CONSTRAINT logiciel_pkey PRIMARY KEY (nlog);

ALTER TABLE ONLY poste
    ADD CONSTRAINT poste_pkey PRIMARY KEY (nposte);

ALTER TABLE ONLY salle
    ADD CONSTRAINT salle_pkey PRIMARY KEY (nsalle);

ALTER TABLE ONLY segment
    ADD CONSTRAINT segment_pkey PRIMARY KEY (indip);


ALTER TABLE ONLY types
    ADD CONSTRAINT types_pkey PRIMARY KEY (typelp);

COMMIT;