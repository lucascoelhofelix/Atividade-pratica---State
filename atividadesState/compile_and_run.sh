#!/bin/bash

echo "Compilando o projeto..."
javac -d . src/main/java/com/example/order/*.java

if [ $? -eq 0 ]; then
    echo "Compilação bem-sucedida!"
    echo ""
    echo "Executando demonstração..."
    echo ""
    java com.example.order.OrderManagementDemo
else
    echo "Erro na compilação!"
    exit 1
fi
