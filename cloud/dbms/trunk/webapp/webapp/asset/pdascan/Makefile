
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/dbms/pdascan
	@mkdir  ../../sea-modules/dbms/pdascan
	@mkdir  ../../sea-modules/dbms/pdascan/1.0.0
	@cp     dist/*.* ../../sea-modules/dbms/pdascan/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/dbms/pdascan/1.0.0"
	@echo