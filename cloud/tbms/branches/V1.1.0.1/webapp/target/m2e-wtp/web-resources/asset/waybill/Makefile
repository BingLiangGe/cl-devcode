
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/waybill
	@mkdir  ../../sea-modules/tms/waybill
	@mkdir  ../../sea-modules/tms/waybill/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/waybill/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/waybill/1.0.0"
	@echo