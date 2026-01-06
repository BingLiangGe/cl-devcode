
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/wbms/warehouse
	@mkdir  ../../sea-modules/wbms/warehouse
	@mkdir  ../../sea-modules/wbms/warehouse/1.0.0
	@cp     dist/*.* ../../sea-modules/wbms/warehouse/1.0.0
	@rm -rf dist
	@echo
	@echo   " deploy to sea-modules/wbms/warehouse/1.0.0"
	@echo
