
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/paas/schedule
	@mkdir  ../../sea-modules/paas/schedule
	@mkdir  ../../sea-modules/paas/schedule/1.0.0
	@cp     dist/*.* ../../sea-modules/paas/schedule/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/paas/schedule/1.0.0"
	@echo