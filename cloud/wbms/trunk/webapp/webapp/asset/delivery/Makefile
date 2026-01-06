
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/wms/delivery
	@mkdir  ../../sea-modules/wms/delivery
	@mkdir  ../../sea-modules/wms/delivery/1.0.0
	@cp     dist/*.* ../../sea-modules/wms/delivery/1.0.0
	@rm -rf dist
	@echo
	@echo   " deploy to sea-modules/wms/delivery/1.0.0"
	@echo
