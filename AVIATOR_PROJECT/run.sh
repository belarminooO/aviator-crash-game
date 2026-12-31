#!/bin/sh
# Compila e abre o jogo. Com "./run.sh test" corre os testes.
cd "$(dirname "$0")" || exit 1
mkdir -p out
javac -encoding UTF-8 -d out $(find src test -name '*.java') || exit 1
cp -R src/res src/Audio out/

if [ "$1" = "test" ]; then
    java -cp out AviatorTest
else
    java -cp out Main
fi
