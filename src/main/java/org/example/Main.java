package org.example;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

class ColaCircular {
    private int[] arreglo;
    private int front, rear, size, capacidad;

    public ColaCircular(int capacidad) {
        this.capacidad = capacidad;
        arreglo = new int[capacidad];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean estaVacia() {
        return size == 0;
    }

    public boolean estaLlena() {
        return size == capacidad;
    }

    public void encolar(int dato) {
        if (estaLlena()) {
            System.out.println("Cola circular llena, no se puede encolar");
            return;
        }
        rear = (rear + 1) % capacidad;
        arreglo[rear] = dato;
        size++;
    }

    public int desencolar() {
        if (estaVacia()) {
            System.out.println("Cola circular vacía, no se puede desencolar");
            return -1;
        }
        int valor = arreglo[front];
        front = (front + 1) % capacidad;
        size--;
        return valor;
    }

    public void mostrar() {
        System.out.print("Cola circular: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacidad;
            System.out.print(arreglo[index] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        // ===================== PILA CON ArrayDeque =====================
        System.out.println("=== Pila de enteros (ArrayDeque) ===");
        ArrayDeque<Integer> pila = new ArrayDeque<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Pila: " + pila);
        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("Elemento en la cima: " + pila.peek());
        System.out.println("Pila final: " + pila);

        System.out.println();

        // ===================== COLA CON LinkedList =====================
        System.out.println("=== Cola de cadenas (LinkedList) ===");
        Queue<String> cola = new LinkedList<>();
        cola.offer("Juan");
        cola.offer("Ana");
        cola.offer("Luis");
        System.out.println("Cola: " + cola);
        System.out.println("Elemento eliminado: " + cola.poll());
        System.out.println("Elemento al frente: " + cola.peek());
        System.out.println("Cola final: " + cola);

        System.out.println();

        // ===================== COLA CIRCULAR =====================
        System.out.println("=== Cola circular de enteros (Arreglo fijo) ===");
        ColaCircular colaCircular = new ColaCircular(5);
        colaCircular.encolar(1);
        colaCircular.encolar(2);
        colaCircular.encolar(3);
        colaCircular.encolar(4);
        colaCircular.encolar(5);
        colaCircular.mostrar();

        colaCircular.desencolar();
        colaCircular.desencolar();
        colaCircular.mostrar();

        colaCircular.encolar(6);
        colaCircular.encolar(7);
        colaCircular.mostrar();
    }
}
