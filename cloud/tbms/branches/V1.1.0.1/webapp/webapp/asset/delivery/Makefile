
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/delivery
	@mkdir  ../../sea-modules/tms/delivery
	@mkdir  ../../sea-modules/tms/delivery/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/delivery/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/delivery/1.0.0"
	@echo