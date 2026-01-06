
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/ttms/device
	@mkdir  ../../sea-modules/ttms/device
	@mkdir  ../../sea-modules/ttms/device/1.0.0
	@cp     dist/*.* ../../sea-modules/ttms/device/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/ttms/device/1.0.0"
	@echo