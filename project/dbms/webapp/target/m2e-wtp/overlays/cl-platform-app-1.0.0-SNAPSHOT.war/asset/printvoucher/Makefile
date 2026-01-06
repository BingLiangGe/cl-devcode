
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/printtms
	@mkdir  ../../sea-modules/tms/printtms
	@mkdir  ../../sea-modules/tms/printtms/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/printtms/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/printtms/1.0.0"
	@echo