
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/bizlog
	@mkdir  ../../sea-modules/tms/bizlog
	@mkdir  ../../sea-modules/tms/bizlog/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/bizlog/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/bizlog/1.0.0"
	@echo