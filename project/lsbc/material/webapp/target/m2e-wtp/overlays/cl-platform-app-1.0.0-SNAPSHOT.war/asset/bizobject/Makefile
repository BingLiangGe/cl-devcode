
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/bizobject
	@mkdir  ../../sea-modules/tms/bizobject
	@mkdir  ../../sea-modules/tms/bizobject/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/bizobject/1.0.0
	@rm -rf dist
	@echo
	@echo   " deploy to sea-modules/tms/bizobject/1.0.0"
	@echo