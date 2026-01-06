
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/dms/order
	@mkdir  ../../sea-modules/dms/order
	@mkdir  ../../sea-modules/dms/order/1.0.0
	@cp     dist/*.* ../../sea-modules/dms/order/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/dms/order/1.0.0"
	@echo