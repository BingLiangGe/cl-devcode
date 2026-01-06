
build:
	@spm-sea

deploy:
	@rm -rf ../../../../common/webapp/paas/index
	@mkdir  ../../../../common/webapp/paas/index
	@mkdir  ../../../../common/webapp/paas/index/1.0.0
	@cp     dist/**/**/**/*.* ../../../../common/webapp/paas/index/1.0.0
	@rm -rf dist
	@rm -rf spm_modules
	@echo
	@echo   " deploy to paas/index/1.0.0"
	@echo

one:
	@make build
	@make deploy