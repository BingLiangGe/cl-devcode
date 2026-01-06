
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/wms/customer
	@mkdir  ../../sea-modules/tms/customer
	@mkdir  ../../sea-modules/tms/customer/1.0.0
	@cp     dist/*.* ../../sea-modules/wms/customer/1.0.0
	@rm -rf dist
	@echo
	@echo   " deploy to sea-modules/wms/customer/1.0.0"
	@echo
