
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/wbms/stockin
	@mkdir  ../../sea-modules/wbms/stockin
	@mkdir  ../../sea-modules/wbms/stockin/1.0.0
	@cp     dist/*.* ../../sea-modules/wbms/stockin/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/wbms/stockin/1.0.0"
	@echo