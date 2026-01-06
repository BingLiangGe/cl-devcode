
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/dbms/presort
	@mkdir  ../../sea-modules/dbms/presort
	@mkdir  ../../sea-modules/dbms/presort/1.0.0
	@cp     dist/*.* ../../sea-modules/dbms/presort/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/dbms/presort/1.0.0"
	@echo