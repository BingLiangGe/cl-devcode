
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/paas/pushmessage
	@mkdir  ../../sea-modules/paas/pushmessage
	@mkdir  ../../sea-modules/paas/pushmessage/1.0.0
	@cp     dist/*.* ../../sea-modules/paas/pushmessage/1.0.0
	@rm -rf dist
	@echo
	@echo   " deploy to sea-modules/paas/pushmessage/1.0.0"
	@echo
