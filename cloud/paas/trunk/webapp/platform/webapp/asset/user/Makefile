
build:
	@spm build

deploy:
	@rm -rf ../../sea-modules/pass/userpwd
	@mkdir  ../../sea-modules/pass/userpwd
	@mkdir  ../../sea-modules/pass/userpwd/1.0.0
	@cp     dist/*.* ../../sea-modules/pass/userpwd/1.0.0
	@rm -rf dist
	@echo
	@echo   "deploy to sea-modules/pass/userpwd/1.0.0"
	@echo