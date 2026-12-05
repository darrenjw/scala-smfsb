# Makefile

SCALA_VERSION=3.3.9

FORCE:
	sbt "testFull; package"

docs: FORCE
	make api
	make mdoc

api:
	sbt doc
	cp -r target/out/jvm/scala-$(SCALA_VERSION)/scala-smfsb/api/* docs/
	git add docs/*

.PHONY: mdoc
mdoc:
	sbt mdoc
	git add docs/*.md

format:
	scalafmt

# stage signed artifacts for all Scala versions and upload to the Central Portal
# (release is then completed manually in the portal UI; use sonaRelease to publish automatically)
release:
	sbt "clean; +publishSigned; sonaUpload"

todo:
	grep "TODO:" src/main/scala/smfsb/*.scala

edit:
	emacs src/main/scala/smfsb/*.scala src/test/scala/*.scala examples/src/main/scala/*.scala &



