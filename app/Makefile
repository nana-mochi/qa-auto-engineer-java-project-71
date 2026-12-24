.PHONY: build

build:
	./gradlew clean build

install:
	./gradlew clean installDist

run-dist:
	./build/install/app/bin/app

lint:
	./gradlew spotlessCheck

test:
	./gradlew test

check:
	./gradlew check