BEGIN TRANSACTION;

/* Question 6 */
DELETE FROM logiciel
	WHERE typelog = 'BeOS';

DELETE FROM salle 
	WHERE indip = '130.120.83';

/* Question 5 */
ALTER TABLE poste
	ADD CONSTRAINT fk_poste_salle
	FOREIGN KEY (nsalle)
	REFERENCES salle (nsalle);

ALTER TABLE poste
	ADD CONSTRAINT fk_poste_segment
	FOREIGN KEY (indip)
	REFERENCES segment (indip);

ALTER TABLE poste
	ADD CONSTRAINT fk_poste_types
	FOREIGN KEY (typeposte)
	REFERENCES types (typelp);

ALTER TABLE logiciel
	ADD CONSTRAINT fk_logiciel_types
	FOREIGN KEY (typelog)
	REFERENCES types (typelp);

ALTER TABLE installer
	ADD CONSTRAINT fk_installer_poste
	FOREIGN KEY (nposte)
	REFERENCES poste (nposte);

ALTER TABLE installer
	ADD CONSTRAINT fk_installer_logiciel
	FOREIGN KEY (nlog)
	REFERENCES logiciel (nlog);

ALTER TABLE salle
	ADD CONSTRAINT fk_salle_segment
	FOREIGN KEY (indip)
	REFERENCES segment (indip);

COMMIT;


