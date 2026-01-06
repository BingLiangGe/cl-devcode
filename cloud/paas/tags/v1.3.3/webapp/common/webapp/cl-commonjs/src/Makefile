
build:
	@spm-sea

deploy:
	@rm -rf ../dist
	@mkdir  ../dist
	@mkdir  ../dist/1.0.1
	@cp     dist/**/**/**/*.* ../dist/1.0.1
	@rm -rf dist
	@echo
	@echo   " deploy to cl-commonjs/dist/1.0.1"
	@echo

one:
	@make build
	@make deploy