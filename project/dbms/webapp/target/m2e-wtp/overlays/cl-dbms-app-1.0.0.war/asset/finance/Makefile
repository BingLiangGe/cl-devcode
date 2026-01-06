
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/dbms/customerfreight
	@mkdir  ../../sea-modules/dbms/customerfreight
	@mkdir  ../../sea-modules/dbms/customerfreight/1.0.0
	@cp     dist/*.* ../../sea-modules/dbms/customerfreight/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/dbms/customerfreight/1.0.0"
	@echo