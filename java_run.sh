#!/bin/bash
# Script de compilation de TOUS les fichiers Java du projet
# Compile tous les .java présents dans le projet vers le dossier build/

# Création du dossier build s'il n'existe pas
mkdir -p build

echo "=== Compilation de tous les fichiers Java vers build/ ==="

# Trouve tous les fichiers .java (hors Lib/ et .git/) et les compile
# -d build : met les .class dans build/ en gardant la structure des packages
find . -name "*.java" -type f \
  | grep -v "./Lib/" \
  | grep -v "/\.git/" \
  | xargs javac -cp ".:Lib/*" -d build 

# Vérification de la compilation
if [ $? -eq 0 ]; then
    echo "Compilation réussie !"
else
    echo "Erreur lors de la compilation"
fi

echo "=== Exécution de TestConnexion ==="

# Exécution depuis le classpath build + drivers
java -cp "build:.:Lib/*" Test.TestConnexion