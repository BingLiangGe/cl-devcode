
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/tms/padprivilege
	@mkdir  ../../sea-modules/tms/padprivilege
	@mkdir  ../../sea-modules/tms/padprivilege/1.0.0
	@cp     dist/*.* ../../sea-modules/tms/padprivilege/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/tms/padprivilege/1.0.0"
	@echo