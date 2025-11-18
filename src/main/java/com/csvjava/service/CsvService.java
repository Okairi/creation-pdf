package com.csvjava.service;


import com.csvjava.model.Registro;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvService {

    public List<Registro> leer(MultipartFile file) throws Exception {
        List<Registro> registros = new ArrayList<>();

        BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()));
        // el readLine nos permite leer el encabezado, ya que lee la primera linea
        //comprobamos que aparte de leer la primera linea esta se captura, entonces ya no estan
        //los encabezados que serian la primera linea
        String linea = br.readLine();
        //aqui imprimimos la primera linea, pero esta al usarla captura la linea como tal, entonces el valor de la
        //primera linea se va, por lo tanto al mostrar en el pdf mostrara
        // todo menos el
        // valor de los encabezados y el primer valor de la fila
        //System.out.println(br.readLine());

        while ( (linea=br.readLine()) != null) {
            String[] cols = linea.split(",");


            String nombre = cols[0];//nombre valor
            LocalTime inicio = LocalTime.parse(cols[1]);
            LocalTime fin = LocalTime.parse(cols[2]);

            long horas = Duration.between(inicio, fin).toHours(); // la clase duration nos ayuda a manejar horas y diferencias

            registros.add(new Registro(nombre, inicio, fin, horas));
        }

        return registros;
    }

    public long totalHoras(List<Registro> registros) {
        return registros.stream().mapToLong(Registro::getHoras).sum();
    }
}