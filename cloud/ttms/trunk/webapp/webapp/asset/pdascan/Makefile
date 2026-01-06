
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/ttms/pdascan
	@mkdir  ../../sea-modules/ttms/pdascan
	@mkdir  ../../sea-modules/ttms/pdascan/1.0.0
	@cp     dist/*.* ../../sea-modules/ttms/pdascan/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/ttms/pdascan/1.0.0"
	@echo