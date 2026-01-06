
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/sign
	@mkdir  ../../sea-modules/tms/sign
	@mkdir  ../../sea-modules/tms/sign/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/sign/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/sign/1.0.0"
	@echo