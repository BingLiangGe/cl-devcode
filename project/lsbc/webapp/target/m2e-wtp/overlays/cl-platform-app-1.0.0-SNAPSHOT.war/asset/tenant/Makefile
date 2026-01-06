
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/tenant
	@mkdir  ../../sea-modules/tms/tenant
	@mkdir  ../../sea-modules/tms/tenant/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/tenant/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/tenant/1.0.0"
	@echo